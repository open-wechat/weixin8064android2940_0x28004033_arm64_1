package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzwz extends zzws<Double> {
    public zzwz(zzxc zzxcVar, String str, Double d16) {
        super(zzxcVar, str, d16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzws
    /* renamed from: zzfb, reason: merged with bridge method [inline-methods] */
    public final Double zzey(String str) {
        try {
            return Double.valueOf(Double.parseDouble(str));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(this.zzbnh).length() + 27 + String.valueOf(str).length());
            return null;
        }
    }
}
