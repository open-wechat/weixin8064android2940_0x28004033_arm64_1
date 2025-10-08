package com.google.android.gms.internal.measurement;

/* loaded from: classes14.dex */
final class zzwy extends zzws<Boolean> {
    public zzwy(zzxc zzxcVar, String str, Boolean bool) {
        super(zzxcVar, str, bool, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzws
    public final /* synthetic */ Boolean zzey(String str) {
        if (zzwn.zzbmi.matcher(str).matches()) {
            return Boolean.TRUE;
        }
        if (zzwn.zzbmj.matcher(str).matches()) {
            return Boolean.FALSE;
        }
        new StringBuilder(String.valueOf(this.zzbnh).length() + 28 + String.valueOf(str).length());
        return null;
    }
}
