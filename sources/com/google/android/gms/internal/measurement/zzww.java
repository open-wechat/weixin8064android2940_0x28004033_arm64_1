package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzww extends zzws<Long> {
    public zzww(zzxc zzxcVar, String str, Long l16) {
        super(zzxcVar, str, l16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzws
    /* renamed from: zzez, reason: merged with bridge method [inline-methods] */
    public final Long zzey(String str) {
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (NumberFormatException unused) {
            new StringBuilder(String.valueOf(this.zzbnh).length() + 25 + String.valueOf(str).length());
            return null;
        }
    }
}
