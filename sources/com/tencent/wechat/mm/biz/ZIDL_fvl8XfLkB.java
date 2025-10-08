package com.tencent.wechat.mm.biz;

import android.content.Context;
import android.util.Log;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;

/* loaded from: classes12.dex */
class ZIDL_fvl8XfLkB extends ZidlBaseBridge implements c {

    /* renamed from: a, reason: collision with root package name */
    public d f203021a;

    private native void ZIDL_HX(long j16, int i16);

    private native void ZIDL_IX(long j16, int i16);

    private native void ZIDL_KX(long j16, int i16, byte[] bArr);

    private native void ZIDL_LX(long j16, int i16);

    private native void ZIDL_OX(long j16, int i16);

    private native void ZIDL_PX(long j16, int i16);

    private native void ZIDL_QX(long j16, int i16);

    private native void ZIDL_RX(long j16, int i16);

    private native void ZIDL_SX(long j16, int i16);

    private native void ZIDL_TX(long j16, int i16);

    private native void ZIDL_UX(long j16, int i16);

    @Override // com.tencent.wechat.mm.biz.c
    public void C(int i16, b1 b1Var) {
        ZIDL_KX(this.nativeHandler, i16, b1Var.toByteArrayOrNull());
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void J(int i16) {
        ZIDL_UX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void K(int i16) {
        ZIDL_OX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void Q(int i16) {
        ZIDL_PX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void R(int i16) {
        ZIDL_SX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void V(int i16) {
        ZIDL_RX(this.nativeHandler, i16);
    }

    public int ZIDL_A() {
        ((cv.q) this.f203021a).getClass();
        int iOptInt = 0;
        try {
            iOptInt = new lf0.g(((gv.i1) ((fv.v) bv4.n0.c(fv.v.class))).Ba()).optInt("updateUnixTimeStamp", 0);
        } catch (lf0.f e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AffBizCppToNativeManagerImpl", "parse pkg config fail, cause by: " + Log.getStackTraceString(e16), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", "get local canvas pkg version: " + iOptInt, null);
        return iOptInt;
    }

    public int ZIDL_B() {
        this.f203021a.getClass();
        return 0;
    }

    public boolean ZIDL_C() {
        ((cv.q) this.f203021a).getClass();
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_time_empty_list_resort, 0) == 1;
    }

    public long ZIDL_D() {
        ((cv.q) this.f203021a).getClass();
        return kc.b();
    }

    public boolean ZIDL_E(int i16) {
        this.f203021a.getClass();
        return false;
    }

    public boolean ZIDL_F() {
        this.f203021a.getClass();
        return false;
    }

    public boolean ZIDL_G() {
        this.f203021a.getClass();
        return false;
    }

    public void ZIDL_HV(int i16) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).p(new cv.l(qVar, i16));
    }

    public void ZIDL_IV(int i16) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).p(new cv.m(qVar, i16));
    }

    public String ZIDL_J() {
        ((cv.q) this.f203021a).getClass();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String strA = vk4.w.f384093f.a();
        oh5.g gVar = jh4.m.f280087d;
        String strA2 = zc1.o0.a(context, strA, (vk4.w) ((oh5.n) jh4.m.f280087d).getValue());
        kotlin.jvm.internal.o.d(strA2);
        return strA2;
    }

    public void ZIDL_KV(int i16) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new cv.j(qVar, i16, null), 2, null);
    }

    public void ZIDL_LV(int i16, byte[] bArr) {
        d dVar = this.f203021a;
        q0 q0Var = (q0) ZidlUtil.mmpbUnSerialize(q0.f203414g, bArr);
        cv.q qVar = (cv.q) dVar;
        qVar.getClass();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new cv.p(q0Var, qVar, i16, null), 2, null);
    }

    public byte[] ZIDL_M(long j16) {
        ((cv.q) this.f203021a).getClass();
        z0 z0Var = new z0();
        i2 i2Var = new i2();
        String strValueOf = String.valueOf(j16);
        bu0.k kVar = bu0.k.f17874g;
        com.tencent.mm.storage.j0 j0Var = com.tencent.mm.storage.j0.f183492a;
        i2Var.f203246d = kVar.o(j0Var.c(strValueOf), 0);
        i2Var.f203247e = (int) kVar.q(j0Var.d(strValueOf), 0L);
        i2Var.f203248f = kVar.o(j0Var.b(strValueOf), 0);
        z0Var.f203672d = i2Var;
        return z0Var.toByteArrayOrNull();
    }

    public byte[] ZIDL_N() {
        w0 w0Var;
        ((cv.q) this.f203021a).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDataMigrateHelper", "doDataMigration", null);
        cv.c0.f206191a = false;
        List<com.tencent.mm.storage.y0> listM1 = bu0.x2.Ra().m1(285212721, 100);
        if (listM1.isEmpty()) {
            cv.c0.f206191a = true;
            ql3.f.INSTANCE.t(1971L, 23L, 1L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDataMigrateHelper", "doDataMigration infoList is empty", null);
            w0Var = w0.f203595h;
            kotlin.jvm.internal.o.f(w0Var, "getDefaultInstance(...)");
        } else {
            LinkedList linkedList = (LinkedList) listM1;
            long j16 = (((com.tencent.mm.storage.y0) linkedList.get(0)).field_orderFlag & (-4294967296L)) >> 32;
            w0 w0Var2 = new w0();
            for (com.tencent.mm.storage.y0 y0Var : listM1) {
                if (y0Var.E0()) {
                    w0Var2.f203596d.add(cv.a3.f206169a.a(y0Var, ((y0Var.field_orderFlag & (-4294967296L)) >> 32) == j16));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDataMigrateHelper", "doDataMigration size = " + linkedList.size(), null);
            cv.c0.f206191a = true;
            w0Var = w0Var2;
        }
        return w0Var.toByteArrayOrNull();
    }

    public void ZIDL_OV(int i16, int i17) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new cv.a(i17), "BizFlutterDigestHelper");
        ((rd5.t0) rd5.t0.f344539d).p(new cv.b(qVar, i16));
    }

    public void ZIDL_PV(int i16, boolean z16) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", "onInitDoneEvent dbInitDone=" + z16, null);
        cv.a3.f206174f = z16;
        if (z16) {
            cv.a3.f206173e = true;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new cv.g(qVar, i16));
    }

    public void ZIDL_QV(int i16, int i17, int i18, int i19) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        ql3.f.INSTANCE.t(i17, i18, i19);
        ((rd5.t0) rd5.t0.f344539d).p(new cv.f(qVar, i16));
    }

    public void ZIDL_RV(int i16, int i17, String str) {
        cv.q qVar = (cv.q) this.f203021a;
        qVar.getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(i17, str);
        ((rd5.t0) rd5.t0.f344539d).p(new cv.h(qVar, i16));
    }

    public void ZIDL_SV(int i16, long j16, int i17, byte[] bArr) {
        d dVar = this.f203021a;
        v3 v3Var = (v3) ZidlUtil.mmpbUnSerialize(v3.f203588m, bArr);
        cv.q qVar = (cv.q) dVar;
        qVar.getClass();
        StringBuilder sb6 = new StringBuilder("onFirstScreenPreResortEvent eventId=");
        sb6.append(j16);
        sb6.append(", scene=");
        sb6.append(i17);
        sb6.append(", sessionId=");
        sb6.append(v3Var != null ? Long.valueOf(v3Var.f203589d) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", sb6.toString(), null);
        ((gv.f0) ((fv.r) bv4.n0.c(fv.r.class))).ob(j16, i17, fv.x.f233752e, qVar.a(v3Var));
        ((rd5.t0) rd5.t0.f344539d).p(new cv.c(qVar, i16));
    }

    public void ZIDL_TV(int i16, long j16, int i17, byte[] bArr) {
        d dVar = this.f203021a;
        v3 v3Var = (v3) ZidlUtil.mmpbUnSerialize(v3.f203588m, bArr);
        cv.q qVar = (cv.q) dVar;
        qVar.getClass();
        StringBuilder sb6 = new StringBuilder("onFirstScreenResortStartEvent eventId=");
        sb6.append(j16);
        sb6.append(", scene=");
        sb6.append(i17);
        sb6.append(", sessionId=");
        sb6.append(v3Var != null ? Long.valueOf(v3Var.f203589d) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", sb6.toString(), null);
        if (!qVar.f206305b.containsKey(Long.valueOf(j16))) {
            cv.f2 f2Var = new cv.f2(j16);
            qVar.f206305b.put(Long.valueOf(j16), f2Var);
            f2Var.f206216b = true;
            nl.d0.f312535a.b(f2Var);
            rd5.u0 u0Var = rd5.t0.f344539d;
            cv.k kVar = new cv.k(j16, qVar);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(kVar, 30000L, false);
        }
        ((gv.f0) ((fv.r) bv4.n0.c(fv.r.class))).ob(j16, i17, fv.x.f233753f, qVar.a(v3Var));
        ((rd5.t0) rd5.t0.f344539d).p(new cv.e(qVar, i16));
    }

    public void ZIDL_UV(int i16, long j16, int i17, byte[] bArr) {
        d dVar = this.f203021a;
        u3 u3Var = (u3) ZidlUtil.mmpbUnSerialize(u3.f203558e, bArr);
        cv.q qVar = (cv.q) dVar;
        qVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AffBizCppToNativeManagerImpl", "onFirstScreenResortEndEvent release ProcLife eventId=" + j16, null);
        ((gv.f0) ((fv.r) bv4.n0.c(fv.r.class))).ob(j16, i17, fv.x.f233754g, new cv.g2(u3Var != null ? u3Var.f203559d : 0L, -1, -1, -1, null, -1, 0L, 0L, -1, null));
        ((rd5.t0) rd5.t0.f344539d).p(new cv.d(qVar, i16));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        d dVar = (d) obj;
        this.f203021a = dVar;
        ((cv.q) dVar).f206304a = this;
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void i(int i16) {
        ZIDL_HX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void p(int i16) {
        ZIDL_IX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void s(int i16) {
        ZIDL_TX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void t(int i16) {
        ZIDL_LX(this.nativeHandler, i16);
    }

    @Override // com.tencent.wechat.mm.biz.c
    public void y(int i16) {
        ZIDL_QX(this.nativeHandler, i16);
    }
}
