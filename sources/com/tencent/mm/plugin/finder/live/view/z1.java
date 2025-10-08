package com.tencent.mm.plugin.finder.live.view;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f110436a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f110437b;

    public z1(int i16, byte[] bArr) {
        this.f110436a = i16;
        this.f110437b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.f110436a == z1Var.f110436a && kotlin.jvm.internal.o.b(this.f110437b, z1Var.f110437b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f110436a) * 31;
        byte[] bArr = this.f110437b;
        return iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public String toString() {
        return "AnchorMicData(applyScene=" + this.f110436a + ", sceneBuffer=" + Arrays.toString(this.f110437b) + ')';
    }

    public /* synthetic */ z1(int i16, byte[] bArr, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? 0 : i16, (i17 & 2) != 0 ? null : bArr);
    }
}
