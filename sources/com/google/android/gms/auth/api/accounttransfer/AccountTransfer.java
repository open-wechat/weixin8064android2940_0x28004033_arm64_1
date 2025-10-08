package com.google.android.gms.auth.api.accounttransfer;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.Api;

/* loaded from: classes11.dex */
public final class AccountTransfer {
    public static final String ACTION_ACCOUNT_EXPORT_DATA_AVAILABLE = "com.google.android.gms.auth.ACCOUNT_EXPORT_DATA_AVAILABLE";
    public static final String ACTION_ACCOUNT_IMPORT_DATA_AVAILABLE = "com.google.android.gms.auth.ACCOUNT_IMPORT_DATA_AVAILABLE";
    public static final String ACTION_START_ACCOUNT_EXPORT = "com.google.android.gms.auth.START_ACCOUNT_EXPORT";
    public static final String KEY_EXTRA_ACCOUNT_TYPE = "key_extra_account_type";
    private static final Api.ClientKey<com.google.android.gms.internal.auth.zzx> zzau;
    private static final Api.AbstractClientBuilder<com.google.android.gms.internal.auth.zzx, zzq> zzav;
    private static final Api<zzq> zzaw;

    @Deprecated
    private static final zze zzax;
    private static final zzt zzay;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.auth.api.accounttransfer.zze, com.google.android.gms.internal.auth.zzw] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.google.android.gms.auth.api.accounttransfer.zzt, com.google.android.gms.internal.auth.zzw] */
    static {
        Api.ClientKey<com.google.android.gms.internal.auth.zzx> clientKey = new Api.ClientKey<>();
        zzau = clientKey;
        zzd zzdVar = new zzd();
        zzav = zzdVar;
        zzaw = new Api<>("AccountTransfer.ACCOUNT_TRANSFER_API", zzdVar, clientKey);
        zzax = new com.google.android.gms.internal.auth.zzw();
        zzay = new com.google.android.gms.internal.auth.zzw();
    }

    private AccountTransfer() {
    }

    public static AccountTransferClient getAccountTransferClient(Activity activity) {
        return new AccountTransferClient(activity);
    }

    public static AccountTransferClient getAccountTransferClient(Context context) {
        return new AccountTransferClient(context);
    }
}
