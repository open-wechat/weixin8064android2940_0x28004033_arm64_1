package com.google.android.gms.common.config;

import android.content.Context;

/* loaded from: classes11.dex */
final class zze extends GservicesValue<Float> {
    public zze(String str, Float f16) {
        super(str, f16);
    }

    private static Float zza(Context context, String str, Float f16) {
        String string = context.getSharedPreferences("gservices-direboot-cache", 0).getString(str, null);
        if (string != null) {
            try {
                return Float.valueOf(Float.parseFloat(string));
            } catch (NumberFormatException unused) {
            }
        }
        return f16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.config.GservicesValue
    public final /* synthetic */ Float retrieve(String str) {
        return GservicesValue.zzmu.zza(this.mKey, (Float) this.mDefaultValue);
    }

    @Override // com.google.android.gms.common.config.GservicesValue
    public final /* synthetic */ Float retrieveFromDirectBootCache(Context context, String str, Float f16) {
        return zza(context, str, f16);
    }
}
