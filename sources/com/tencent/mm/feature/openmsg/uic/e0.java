package com.tencent.mm.feature.openmsg.uic;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;

/* loaded from: classes6.dex */
public final class e0 extends a0 {

    /* renamed from: d, reason: collision with root package name */
    public final NetworkDeviceInfo f63385d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f63386e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(n0 n0Var, NetworkDeviceInfo networkDeviceInfo, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        super(n0Var);
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(networkDeviceInfo, "networkDeviceInfo");
        this.f63385d = networkDeviceInfo;
        this.f63386e = z16;
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
