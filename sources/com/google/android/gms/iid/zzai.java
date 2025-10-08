package com.google.android.gms.iid;

/* loaded from: classes11.dex */
abstract class zzai {
    private static zzai zzcy;

    public static synchronized zzai zzw() {
        if (zzcy == null) {
            zzcy = new zzac();
        }
        return zzcy;
    }

    public abstract zzaj<Boolean> zzd(String str, boolean z16);
}
