package com.google.android.gms.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.common.logging.Logger;
import com.google.android.gms.internal.auth.zzbr;

/* loaded from: classes11.dex */
final class zzl implements zzm<Boolean> {
    private final /* synthetic */ String zzw;

    public zzl(String str) {
        this.zzw = str;
    }

    @Override // com.google.android.gms.auth.zzm
    public final /* synthetic */ Boolean zze(IBinder iBinder) throws GoogleAuthException {
        Bundle bundle = (Bundle) zzg.zzd(com.google.android.gms.internal.auth.zzi.zzd(iBinder).zzd(this.zzw));
        String string = bundle.getString("Error");
        Intent intent = (Intent) bundle.getParcelable("userRecoveryIntent");
        zzbr zzbrVarZzh = zzbr.zzh(string);
        if (zzbr.SUCCESS.equals(zzbrVarZzh)) {
            return Boolean.TRUE;
        }
        if (!zzbr.zzd(zzbrVarZzh)) {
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
