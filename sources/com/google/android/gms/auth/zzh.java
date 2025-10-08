package com.google.android.gms.auth;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.auth.zzbr;
import java.io.IOException;

/* loaded from: classes11.dex */
final class zzh implements zzm<TokenData> {
    private final /* synthetic */ Bundle val$options;
    private final /* synthetic */ Account zzr;
    private final /* synthetic */ String zzs;

    public zzh(Account account, String str, Bundle bundle) {
        this.zzr = account;
        this.zzs = str;
        this.val$options = bundle;
    }

    @Override // com.google.android.gms.auth.zzm
    public final /* synthetic */ TokenData zze(IBinder iBinder) throws IOException, GoogleAuthException {
        Bundle bundle = (Bundle) zzg.zzd(com.google.android.gms.internal.auth.zzi.zzd(iBinder).zzd(this.zzr, this.zzs, this.val$options));
        TokenData tokenDataZzd = TokenData.zzd(bundle, "tokenDetails");
        if (tokenDataZzd != null) {
            return tokenDataZzd;
        }
        String string = bundle.getString("Error");
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        zzbr zzbrVarZzh = zzbr.zzh(string);
        if (!zzbr.zzd(zzbrVarZzh)) {
            if (zzbr.NETWORK_ERROR.equals(zzbrVarZzh) || zzbr.SERVICE_UNAVAILABLE.equals(zzbrVarZzh)) {
                throw new IOException(string);
            }
            throw new GoogleAuthException(string);
        }
        Logger logger = zzg.zzq;
        String strValueOf = String.valueOf(zzbrVarZzh);
        StringBuilder sb6 = new StringBuilder(strValueOf.length() + 31);
        sb6.append("isUserRecoverableError status: ");
        sb6.append(strValueOf);
        logger.w("GoogleAuthUtil", sb6.toString());
        throw new UserRecoverableAuthException(string, intent);
    }
}
