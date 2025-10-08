package com.google.android.gms.auth.api.signin.internal;

/* loaded from: classes11.dex */
public class HashAccumulator {
    private static int zzad = 31;
    private int zzae = 1;

    public HashAccumulator addBoolean(boolean z16) {
        this.zzae = (zzad * this.zzae) + (z16 ? 1 : 0);
        return this;
    }

    public HashAccumulator addObject(Object obj) {
        this.zzae = (zzad * this.zzae) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int hash() {
        return this.zzae;
    }
}
