package com.google.android.gms.common.config;

import android.content.Context;

/* loaded from: classes11.dex */
final class zzb extends GservicesValue<Long> {
    public zzb(String str, Long l16) {
        super(str, l16);
    }

    private static Long zza(Context context, String str, Long l16) {
        String string = context.getSharedPreferences("gservices-direboot-cache", 0).getString(str, null);
        if (string != null) {
            try {
                return Long.valueOf(Long.parseLong(string));
            } catch (NumberFormatException unused) {
            }
        }
        return l16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.config.GservicesValue
    public final /* synthetic */ Long retrieve(String str) {
        return GservicesValue.zzmu.getLong(this.mKey, (Long) this.mDefaultValue);
    }

    @Override // com.google.android.gms.common.config.GservicesValue
    public final /* synthetic */ Long retrieveFromDirectBootCache(Context context, String str, Long l16) {
        return zza(context, str, l16);
    }
}
