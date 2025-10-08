package com.tencent.wechat.aff.iam_scan;

import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;

/* loaded from: classes13.dex */
class ZIDL__CzVbChcB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public final t f202773a;

    public ZIDL__CzVbChcB(Object obj) {
        t tVar = (t) obj;
        this.f202773a = tVar;
        tVar.getClass();
    }

    private native void ZIDL_AX(long j16, long j17);

    private native void ZIDL_BX(long j16, long j17);

    private native void ZIDL_CX(long j16, long j17);

    private native void ZIDL_DX(long j16, long j17);

    public void ZIDL_AV(long j16, long j17, long j18) {
        gc5.v vVar = ((gc5.t) this.f202773a).f237437a;
        vVar.getClass();
        zs4.b.g(new gc5.h(j17, vVar, j18));
    }

    public void ZIDL_BV(long j16, long j17, long j18, byte[] bArr) {
        e eVar = (e) ZidlUtil.mmpbUnSerialize(e.f202806i, bArr);
        gc5.t tVar = (gc5.t) this.f202773a;
        if (eVar == null) {
            tVar.getClass();
        } else {
            gc5.v vVar = tVar.f237437a;
            vVar.h(new gc5.q(vVar, tVar, j17, j18, eVar));
        }
    }

    public void ZIDL_CV(long j16, byte[] bArr) {
        zs4.b.g(new gc5.s((g0) ZidlUtil.mmpbUnSerialize(g0.f202833f, bArr), ((gc5.t) this.f202773a).f237437a));
    }

    public void ZIDL_DV(long j16, long j17, byte[] bArr) {
        y yVar = (y) ZidlUtil.mmpbUnSerialize(y.f202936f, bArr);
        gc5.t tVar = (gc5.t) this.f202773a;
        if (yVar == null) {
            tVar.getClass();
            return;
        }
        gc5.v vVar = tVar.f237437a;
        f0 f0Var = vVar.f237443d;
        if (!(f0Var != null && f0Var.f202820d == j17) || yVar.f202938e == 0) {
            return;
        }
        z zVar = yVar.f202937d;
        z zVar2 = z.FrameCacheReplaced;
        z zVar3 = z.FrameCacheConsumed;
        if (zVar == zVar2 || zVar == zVar3) {
            vVar.h(new gc5.o(vVar, yVar, j17));
            if (yVar.f202937d == zVar3) {
                zs4.b.g(new gc5.p(vVar));
            }
        }
    }
}
