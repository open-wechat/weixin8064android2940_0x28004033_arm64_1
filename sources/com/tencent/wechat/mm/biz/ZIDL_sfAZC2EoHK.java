package com.tencent.wechat.mm.biz;

import com.tencent.mm.plugin.webview.ui.tools.newjsapi.z4;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.concurrent.atomic.AtomicLong;
import nt0.kc;
import org.json.JSONException;

/* loaded from: classes12.dex */
class ZIDL_sfAZC2EoHK {
    static {
        new AtomicLong(0L);
    }

    private void ZIDL_AX(Object obj, boolean z16) throws JSONException {
        lv.c cVar = (lv.c) ((x) obj);
        cVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MBJsApiManulResort", " onWechatIntoActive requestAdFetchingWithResortAsync =" + z16, null);
        lv.d dVar = cVar.f300809a;
        di5.l lVarR = dVar.r();
        l23.a0 a0Var = new l23.a0();
        a0Var.put("result", z16);
        dVar.m(a0Var);
        lVarR.invoke(a0Var);
    }

    private void ZIDL_BBX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_BX(Object obj) {
        z4 z4Var = (z4) ((i) obj);
        z4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiNotifyHotNewsFeedStatus", "notifyHotNewsFeedStatus complete", null);
        gj4.g gVar = z4Var.f176543a.f247399d;
        gj4.y2 y2Var = z4Var.f176544b;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
    }

    private void ZIDL_CX(Object obj, byte[] bArr) {
        q0 q0Var = (q0) ZidlUtil.mmpbUnSerialize(q0.f203414g, bArr);
        ((cv.e0) ((l) obj)).getClass();
        kotlinx.coroutines.h2 h2Var = kotlinx.coroutines.h2.f293122d;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(h2Var, kotlinx.coroutines.internal.b0.f293133a, null, new cv.d0(q0Var, null), 2, null);
    }

    private void ZIDL_DX(Object obj) {
        ((av.o1) ((z) obj)).getClass();
        cv.w0.f206343a.i().x("KeyBizLastGetLiveInfoTimeStamp", kc.e());
    }

    private void ZIDL_FX(Object obj) {
        ((m) obj).getClass();
    }

    private void ZIDL_HX(Object obj) {
        ((p) obj).getClass();
    }

    private void ZIDL_IX(Object obj) {
        ((o) obj).getClass();
    }

    private void ZIDL_JBX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_JX(Object obj) {
        ((t) obj).getClass();
    }

    private void ZIDL_KBX(Object obj) {
        ((u) obj).getClass();
    }

    private void ZIDL_KX(Object obj) {
        ((s) obj).getClass();
    }

    private void ZIDL_LX(Object obj) {
        ((v) obj).getClass();
    }

    private void ZIDL_MBX(Object obj) {
        ((y) obj).getClass();
    }

    private void ZIDL_MX(Object obj) {
        ((q) obj).getClass();
    }

    private void ZIDL_NBX(Object obj) {
        ((a0) obj).getClass();
    }

    private void ZIDL_NX(Object obj) {
        ((r) obj).getClass();
    }

    private void ZIDL_OBX(Object obj) {
        ((h) obj).complete();
    }

    private void ZIDL_OX(Object obj) {
        ((b0) obj).getClass();
    }

    private void ZIDL_PBX(Object obj) {
        ((g) obj).getClass();
    }

    private void ZIDL_PX(Object obj) {
        ((n) obj).getClass();
    }

    private void ZIDL_QX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_RX(Object obj) {
        ((k) obj).getClass();
    }

    private void ZIDL_SX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_TX(Object obj) {
        ((w) obj).getClass();
    }

    private void ZIDL_UX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_VX(Object obj) {
        ((j) obj).getClass();
    }

    public native int ZIDL_AB(long j16);

    public native void ZIDL_AV(long j16, Object obj);

    public native void ZIDL_BBV(long j16, Object obj, int i16);

    public native void ZIDL_BV(long j16, Object obj, String str);

    public native int ZIDL_CB(long j16);

    public native void ZIDL_CV(long j16, Object obj);

    public native int ZIDL_DB(long j16);

    public native void ZIDL_DV(long j16, Object obj);

    public native byte[] ZIDL_E(long j16, int i16);

    public native byte[] ZIDL_EB(long j16);

    public native boolean ZIDL_FB(long j16);

    public native void ZIDL_FV(long j16, Object obj, String str, String str2, int i16, byte[] bArr);

    public native boolean ZIDL_G(long j16);

    public native byte[] ZIDL_GB(long j16, long j17);

    public native long ZIDL_HB(long j16, String str);

    public native void ZIDL_HV(long j16, Object obj);

    public native void ZIDL_IB(long j16);

    public native void ZIDL_IV(long j16, Object obj);

    public native void ZIDL_JBV(long j16, Object obj);

    public native void ZIDL_JV(long j16, Object obj);

    public native void ZIDL_KBV(long j16, Object obj, boolean z16);

    public native void ZIDL_KV(long j16, Object obj);

    public native byte[] ZIDL_LB(long j16);

    public native void ZIDL_LV(long j16, Object obj);

    public native void ZIDL_MBV(long j16, Object obj, int i16, String str);

    public native void ZIDL_MV(long j16, Object obj, int i16, long j17);

    public native void ZIDL_NBV(long j16, Object obj, int i16);

    public native void ZIDL_NV(long j16, Object obj);

    public native void ZIDL_OBV(long j16, Object obj, int i16, byte[] bArr);

    public native void ZIDL_OV(long j16, Object obj, boolean z16);

    public native void ZIDL_PBV(long j16, Object obj, String str, String str2);

    public native void ZIDL_PV(long j16, Object obj, byte[] bArr);

    public native void ZIDL_QB(long j16);

    public native void ZIDL_QV(long j16, Object obj, byte[] bArr);

    public native String ZIDL_RB(long j16);

    public native void ZIDL_RV(long j16, Object obj, String str);

    public native void ZIDL_SB(long j16);

    public native void ZIDL_SV(long j16, Object obj, int i16, int i17, byte[] bArr);

    public native void ZIDL_TV(long j16, Object obj, String str);

    public native void ZIDL_UV(long j16, Object obj, String str, long j17);

    public native void ZIDL_VV(long j16, Object obj, String str, long j17);

    public native void ZIDL_W(long j16, boolean z16);

    public native void ZIDL_X(long j16, int i16);

    public native void ZIDL_Y(long j16, boolean z16);

    public native String ZIDL_Z(long j16);

    public native void ZIDL_sfAZC2EoHC(Object obj, String str, String str2);
}
