package com.tencent.wechat.mm.biz;

import com.tencent.wechat.zidl2.ZidlBaseBridge;

/* loaded from: classes8.dex */
class ZIDL_fvl8iIsEB extends ZidlBaseBridge implements e {

    /* renamed from: a, reason: collision with root package name */
    public f f203022a;

    private native void ZIDL_AX(long j16, int i16);

    private native void ZIDL_BX(long j16, int i16);

    private native void ZIDL_CX(long j16, int i16);

    @Override // com.tencent.wechat.mm.biz.e
    public void D(int i16) {
        ZIDL_AX(this.nativeHandler, i16);
    }

    public void ZIDL_AV(int i16, String str) {
        cv.u uVar = (cv.u) this.f203022a;
        uVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizDynamicCardMrgEventImpl", "onAdServerInfoEvent adinfo=" + str, null);
        if (cv.m0.f206268a.b() && str != null) {
            ((gv.f0) ((fv.r) bv4.n0.c(fv.r.class))).lb(1, str);
        }
        ((rd5.t0) rd5.t0.f344539d).p(new cv.r(uVar, i16));
    }

    public void ZIDL_BV(int i16, String str) {
        cv.u uVar = (cv.u) this.f203022a;
        uVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizDynamicCardMrgEventImpl", "onRecFeedsAdServerInfoEvent adinfo=" + str, null);
        cv.m0 m0Var = cv.m0.f206268a;
        if (((Boolean) ((oh5.n) cv.m0.f206272e).getValue()).booleanValue() && str != null) {
            ((gv.f0) ((fv.r) bv4.n0.c(fv.r.class))).lb(2, str);
        }
        ((rd5.t0) rd5.t0.f344539d).p(new cv.t(uVar, i16));
    }

    public void ZIDL_CV(int i16, int i17, long j16, String str, String str2) {
        cv.u uVar = (cv.u) this.f203022a;
        uVar.getClass();
        if (str != null && str2 != null) {
            if (i17 == 1 && cv.m0.f206268a.b()) {
                ((gv.f0) ((fv.r) bv4.n0.c(fv.r.class))).Pa(j16, str, str2);
            }
            if (i17 == 2) {
                cv.m0 m0Var = cv.m0.f206268a;
                if (((Boolean) ((oh5.n) cv.m0.f206270c).getValue()).booleanValue()) {
                    ((gv.s1) ((fv.v) bv4.n0.c(fv.v.class))).Pa(j16, str, str2);
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).p(new cv.s(uVar, i16));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        f fVar = (f) obj;
        this.f203022a = fVar;
        ((cv.u) fVar).f206331a = this;
    }

    @Override // com.tencent.wechat.mm.biz.e
    public void d(int i16) {
        ZIDL_CX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.e
    public void j(int i16) {
        ZIDL_BX(this.nativeHandler, i16);
    }
}
