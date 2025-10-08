package com.google.android.gms.internal.wearable;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.Arrays;

/* loaded from: classes14.dex */
final class zzv {
    final int tag;
    final byte[] zzhm;

    public zzv(int i16, byte[] bArr) {
        this.tag = i16;
        this.zzhm = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzv)) {
            return false;
        }
        zzv zzvVar = (zzv) obj;
        return this.tag == zzvVar.tag && Arrays.equals(this.zzhm, zzvVar.zzhm);
    }

    public final int hashCode() {
        return ((this.tag + u5.CTRL_INDEX) * 31) + Arrays.hashCode(this.zzhm);
    }
}
