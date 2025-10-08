package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzwx extends zzws<Integer> {
    public zzwx(zzxc zzxcVar, String str, Integer num) {
        super(zzxcVar, str, num, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzws
    /* renamed from: zzfa, reason: merged with bridge method [inline-methods] */
    public final Integer zzey(String str) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(this.zzbnh).length() + 28 + String.valueOf(str).length());
            return null;
        }
    }
}
