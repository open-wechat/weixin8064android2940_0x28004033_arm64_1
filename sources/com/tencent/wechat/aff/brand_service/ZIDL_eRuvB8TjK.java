package com.tencent.wechat.aff.brand_service;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.mm.brand_service.l0;
import com.tencent.wechat.mm.brand_service.m0;
import com.tencent.wechat.mm.brand_service.x0;
import com.tencent.wechat.zidl2.ZidlUtil;
import gu.d2;
import gu.g2;
import gu.x3;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.f0;
import ou.o0;
import r53.i3;
import rd5.t0;
import rg0.j1;

/* loaded from: classes12.dex */
class ZIDL_eRuvB8TjK {

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f202656a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f202657b = new ConcurrentHashMap();

    static {
        new AtomicLong(0L);
    }

    private void ZIDL_ABX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_AI(int i16, byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202656a;
        concurrentHashMap.size();
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            o oVar = (o) entry.getValue();
            m0 m0Var = (m0) ZidlUtil.mmpbUnSerialize(m0.f203933o, bArr);
            ((ku.b) oVar).getClass();
            ku.h hVar = ku.h.f294039a;
            m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "subscribeEvent: onDataChangeEventV3, eventType -> " + i16 + " recInfo isWaterfallFlow -> " + m0Var.f203941n, null);
            if (i16 == 2 && m0Var.f203941n) {
                ((gj1.d) ((hj1.l) n0.c(hj1.l.class))).fa(hj1.b.A);
            }
            if (i16 == 7) {
                ((g2) ((iu.j) n0.c(iu.j.class))).f255924m = true;
                ku.h.f294039a.a();
            }
        }
    }

    private void ZIDL_BBX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_CBI(boolean z16, String str, byte[] bArr) {
        ConcurrentHashMap concurrentHashMap = this.f202657b;
        concurrentHashMap.size();
        Iterator it = concurrentHashMap.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            s.e.a(entry.getValue());
            throw null;
        }
    }

    private void ZIDL_CX(Object obj, byte[] bArr) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_DX(Object obj, boolean z16) {
        vu.n nVar = (vu.n) ((t) obj);
        nVar.getClass();
        m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr]updateNotifyMsgAff isUpdateSuccess " + z16, null);
        if (z16) {
            f0 f0Var = nVar.f386166a;
            int i16 = f0Var.f292775d + 1;
            f0Var.f292775d = i16;
            if (i16 == nVar.f386167b) {
                List list = vu.p.f386170a;
                m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr]performUpdate onUpdateMainSession...", null);
                ku.h.f294039a.a();
            }
        }
    }

    private void ZIDL_EBX(Object obj) {
        ((m) obj).getClass();
    }

    private void ZIDL_EX(Object obj, boolean z16) {
        ((x3) ((b) obj)).getClass();
        if (z16) {
            m2.j("MicroMsg.PluginBrandEcs", "[BRS]cleanUnExpiredNotifyMsg success", null);
            ku.h hVar = ku.h.f294039a;
            if (((u1) ((i3) j1.s(i3.class))).ga().p("service_officialaccounts") == null) {
                m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "Restart WeChat service number box is not in the main interface", null);
            } else {
                m2.j("MicroMsg.BrandEcsFlutterDigestHelper", "Restart WeChat service number box update main digest info", null);
                hVar.a();
            }
        }
    }

    private void ZIDL_FX(Object obj) {
        ((f) obj).getClass();
    }

    private void ZIDL_GX(Object obj) {
        ((s) obj).getClass();
    }

    private void ZIDL_IX(Object obj) {
        ((i) obj).getClass();
    }

    private void ZIDL_JX(Object obj) {
        ((j) obj).getClass();
    }

    private void ZIDL_KX(Object obj) {
        ((k) obj).getClass();
    }

    private void ZIDL_LX(Object obj) {
        ((r) obj).getClass();
    }

    private void ZIDL_MBX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_MX(Object obj) {
        ((g) obj).getClass();
    }

    private void ZIDL_NBX(Object obj, byte[] bArr) {
        m0 m0Var = (m0) ZidlUtil.mmpbUnSerialize(m0.f203933o, bArr);
        ((d2) ((e) obj)).getClass();
        Iterator it = m0Var.f203935e.iterator();
        while (it.hasNext()) {
            l0 l0Var = (l0) it.next();
            if (l0Var.f203907e == 1000) {
                x0 x0Var = new x0();
                x0Var.parseFrom(l0Var.f203909g.f181696a);
                if (l0Var.f203911i) {
                    m2.j("MicroMsg.FlutterBrandServiceFeatureService", "[BRS] preload mb card, start, frameSetName: " + x0Var.f204080d + ", frameSetDataLen: " + x0Var.f204081e.length(), null);
                    bv4.m mVar = (nu.i) n0.c(nu.i.class);
                    String str = x0Var.f204080d;
                    kotlin.jvm.internal.o.f(str, "getFrameSetName(...)");
                    String str2 = x0Var.f204081e;
                    kotlin.jvm.internal.o.f(str2, "getFrameSetData(...)");
                    o0 o0Var = (o0) mVar;
                    o0Var.getClass();
                    if (o0Var.Pa()) {
                        ((t0) t0.f344539d).j(new ou.n0(o0Var, str, str2), 1500L);
                    }
                } else {
                    m2.j("MicroMsg.FlutterBrandServiceFeatureService", "[BRS] preload mb card, need_preload is false, frameSetName: " + x0Var.f204080d + ", frameSetDataLen: " + x0Var.f204081e.length(), null);
                }
            }
        }
    }

    private void ZIDL_OBX(Object obj) {
        ((n) obj).getClass();
    }

    private void ZIDL_OX(Object obj) {
        ((d) obj).getClass();
    }

    private void ZIDL_PBX(Object obj) {
        ((h) obj).getClass();
    }

    private void ZIDL_PX(Object obj) {
        ((c) obj).getClass();
    }

    private void ZIDL_QBX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_RBX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_RX(Object obj) {
        s.e.a(obj);
        throw null;
    }

    private void ZIDL_TBX(Object obj) {
        ((l) obj).getClass();
    }

    private void ZIDL_TX(Object obj) {
        ((p) obj).getClass();
    }

    private void ZIDL_UX(Object obj) {
        ((q) obj).getClass();
    }

    public native void ZIDL_ABV(long j16, Object obj, int i16, String str);

    public native boolean ZIDL_B(long j16);

    public native void ZIDL_BBV(long j16, Object obj, int i16);

    public native void ZIDL_CV(long j16, Object obj, long j17, int i16);

    public native void ZIDL_DB(long j16, boolean z16, String str, byte[] bArr);

    public native void ZIDL_DV(long j16, Object obj, long j17, long j18);

    public native void ZIDL_EBV(long j16, Object obj, String str, String str2);

    public native void ZIDL_EV(long j16, Object obj);

    public native boolean ZIDL_FB(long j16, String str);

    public native void ZIDL_FV(long j16, Object obj, String str, String str2, int i16, byte[] bArr);

    public native boolean ZIDL_GB(long j16, String[] strArr);

    public native void ZIDL_GV(long j16, Object obj, byte[] bArr);

    public native boolean ZIDL_H(long j16);

    public native boolean ZIDL_HB(long j16, String str);

    public native void ZIDL_IB(long j16);

    public native void ZIDL_IV(long j16, Object obj);

    public native byte[] ZIDL_JB(long j16, byte[] bArr, int i16);

    public native void ZIDL_JV(long j16, Object obj, int i16, long j17);

    public native void ZIDL_KB(long j16);

    public native void ZIDL_KV(long j16, Object obj);

    public native boolean ZIDL_LB(long j16);

    public native void ZIDL_LV(long j16, Object obj, boolean z16);

    public native void ZIDL_MBV(long j16, Object obj, int i16);

    public native void ZIDL_MV(long j16, Object obj, byte[] bArr);

    public native boolean ZIDL_N(long j16, long j17, int i16);

    public native void ZIDL_NBV(long j16, Object obj);

    public native void ZIDL_OBV(long j16, Object obj, long j17);

    public native void ZIDL_OV(long j16, Object obj, String str);

    public native void ZIDL_PBV(long j16, Object obj, long j17);

    public native void ZIDL_PV(long j16, Object obj, String str, long j17);

    public native void ZIDL_Q(long j16, int i16, byte[] bArr);

    public native void ZIDL_QBV(long j16, Object obj);

    public native void ZIDL_RBV(long j16, Object obj);

    public native void ZIDL_RV(long j16, Object obj, int i16);

    public native void ZIDL_S(long j16);

    public native boolean ZIDL_SB(long j16);

    public native void ZIDL_TBV(long j16, Object obj);

    public native void ZIDL_TV(long j16, Object obj);

    public native void ZIDL_UV(long j16, Object obj, int i16, int i17, String[] strArr, byte[] bArr);

    public native void ZIDL_V(long j16);

    public native void ZIDL_W(long j16);

    public native void ZIDL_X(long j16, byte[] bArr);

    public native void ZIDL_Y(long j16, boolean z16);

    public native byte[] ZIDL_Z(long j16);

    public native void ZIDL_eRuvB8TjC(Object obj, String str, String str2);
}
