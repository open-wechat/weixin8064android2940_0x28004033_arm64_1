package com.google.android.gms.common.config;

import android.content.Context;

/* loaded from: classes11.dex */
final class zzd extends GservicesValue<Double> {
    public zzd(String str, Double d16) {
        super(str, d16);
    }

    private static Double zza(Context context, String str, Double d16) {
        String string = context.getSharedPreferences("gservices-direboot-cache", 0).getString(str, null);
        if (string != null) {
            try {
                return Double.valueOf(Double.parseDouble(string));
            } catch (NumberFormatException unused) {
            }
        }
        return d16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.config.GservicesValue
    public final /* synthetic */ Double retrieve(String str) {
        return GservicesValue.zzmu.zza(this.mKey, (Double) this.mDefaultValue);
    }

    @Override // com.google.android.gms.common.config.GservicesValue
    public final /* synthetic */ Double retrieveFromDirectBootCache(Context context, String str, Double d16) {
        return zza(context, str, d16);
    }
}
