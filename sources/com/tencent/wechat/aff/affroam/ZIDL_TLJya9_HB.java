package com.tencent.wechat.aff.affroam;

import android.content.Context;
import android.os.BatteryManager;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.backup.roambackup.service.RoamForegroundService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.b4;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import nt0.n8;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;

/* loaded from: classes7.dex */
class ZIDL_TLJya9_HB extends ZidlBaseBridge implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public h0 f202337a;

    private native void ZIDL_AX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_EX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_FX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_GX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_IX(long j16, long j17, byte[] bArr, boolean z16);

    private native void ZIDL_UX(long j16, long j17, String str);

    @Override // com.tencent.wechat.aff.affroam.g0
    public void F(long j16, ArrayList arrayList) {
        ZIDL_GX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    @Override // com.tencent.wechat.aff.affroam.g0
    public void O(long j16, ArrayList arrayList) {
        ZIDL_FX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    @Override // com.tencent.wechat.aff.affroam.g0
    public void P(long j16, ArrayList arrayList) {
        ZIDL_EX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    public boolean ZIDL_AB() {
        ((ah1.a1) this.f202337a).getClass();
        return !((b4) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ma()).q0();
    }

    public void ZIDL_AV(long j16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).p(new ah1.j0(a1Var, j16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.util.List] */
    public String ZIDL_B(int i16) {
        ((ah1.a1) this.f202337a).getClass();
        List listC = ph5.b0.c(Integer.valueOf(i16));
        boolean zIsEmpty = listC.isEmpty();
        ph5.p0 p0Var = ph5.p0.f327427d;
        if (!zIsEmpty) {
            ?? I = ((kz2.b) lz2.a.a()).i(ph5.n0.e0(listC, ",", null, null, 0, null, null, 62, null));
            if (I != 0) {
                p0Var = I;
            }
        }
        return p0Var.isEmpty() ^ true ? (String) p0Var.get(0) : "null";
    }

    public void ZIDL_BB(boolean z16) {
        ((ah1.a1) this.f202337a).getClass();
        ah1.c.f3321c = z16;
        ((rd5.t0) rd5.t0.f344539d).B(new ah1.v0(z16));
    }

    public String ZIDL_C(String username) {
        ((ah1.a1) this.f202337a).getClass();
        kotlin.jvm.internal.o.g(username, "username");
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        if (d3.E4(username)) {
            ((o53.a) u0Var).getClass();
            String strD = nt0.x1.d(username, username);
            kotlin.jvm.internal.o.d(strD);
            return strD;
        }
        ((o53.a) u0Var).getClass();
        String strC = nt0.x1.c(username);
        kotlin.jvm.internal.o.d(strC);
        return strC;
    }

    public void ZIDL_CB() {
        ((ah1.a1) this.f202337a).getClass();
        ((rd5.t0) rd5.t0.f344539d).h(ah1.i0.f3386d, "endRecover");
    }

    public String[] ZIDL_D(int i16) {
        ((ah1.a1) this.f202337a).getClass();
        Set setA = ph5.o1.a(Integer.valueOf(i16));
        HashSet hashSet = new HashSet();
        Iterator it = setA.iterator();
        while (it.hasNext()) {
            ArrayList arrayListO2 = kz2.r.aa().o2(String.valueOf(((Number) it.next()).intValue()));
            if (arrayListO2 != null) {
                ph5.h0.u(hashSet, arrayListO2);
            }
        }
        return ZidlUtil.stringListToArray(new ArrayList(hashSet));
    }

    public void ZIDL_DB(boolean z16) {
        ((ah1.a1) this.f202337a).getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.y0(z16));
    }

    public void ZIDL_EV(long j16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.l0(a1Var, j16));
    }

    public void ZIDL_FV(long j16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        n8.e().g(new q53.i(rg0.j1.b().f345553k, 1, new yg1.b(new ah1.o0(a1Var, j16))));
        m2.j("AutoBindHelper", "post NetSceneGetOnlineInfo into NetSceneQueue", null);
    }

    public void ZIDL_GV(long j16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.m0(a1Var, j16));
    }

    public String[] ZIDL_H() {
        ((ah1.a1) this.f202337a).getClass();
        r6 r6Var = com.tencent.mm.plugin.backup.roambackup.u1.f87321c;
        if (!r6Var.m()) {
            r6Var.H();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(r6Var.o());
        arrayList.add(nt0.w1.s());
        arrayList.add(hh1.q.f261632a.b());
        return ZidlUtil.stringListToArray(arrayList);
    }

    public void ZIDL_IV(long j16, byte[] bArr) throws JSONException {
        h0 h0Var = this.f202337a;
        t0 device = (t0) ZidlUtil.mmpbUnSerialize(t0.f202591o, bArr);
        ah1.a1 a1Var = (ah1.a1) h0Var;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(device, "device");
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        tt.x xVar = (tt.x) bv4.n0.c(tt.x.class);
        String str = device.f202597i;
        kotlin.jvm.internal.o.f(str, "getUriPath(...)");
        ((com.tencent.mm.plugin.backup.roambackup.o1) xVar).Ia(string, str, 8000L, new ah1.h0(a1Var, j16, device));
    }

    public boolean ZIDL_J(byte[] bArr) {
        h0 h0Var = this.f202337a;
        u device = (u) ZidlUtil.mmpbUnSerialize(u.f202602h, bArr);
        ((ah1.a1) h0Var).getClass();
        kotlin.jvm.internal.o.g(device, "device");
        Context context = a3.f181960a;
        mh1.g gVar = mh1.g.f304946a;
        kotlin.jvm.internal.o.d(context);
        return gVar.b(context, ih1.d.f270020i.a(device));
    }

    public boolean ZIDL_K(byte[] bArr) {
        h0 h0Var = this.f202337a;
        u device = (u) ZidlUtil.mmpbUnSerialize(u.f202602h, bArr);
        ((ah1.a1) h0Var).getClass();
        kotlin.jvm.internal.o.g(device, "device");
        ih1.d dVarA = ih1.d.f270020i.a(device);
        boolean z16 = true;
        if (dVarA.f270026f.length() == 0) {
            return false;
        }
        ArrayList arrayList = (ArrayList) kh1.v.f289500a.b();
        if (arrayList.isEmpty()) {
            z16 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (kotlin.jvm.internal.o.b(((ih1.d) it.next()).f270026f, dVarA.f270026f)) {
                    break;
                }
            }
            z16 = false;
        }
        return z16;
    }

    public int ZIDL_L() {
        ((ah1.a1) this.f202337a).getClass();
        Object systemService = a3.f181960a.getSystemService("batterymanager");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        return ((BatteryManager) systemService).getIntProperty(4);
    }

    public byte[] ZIDL_M(String deviceId) {
        t0 t0Var;
        ((ah1.a1) this.f202337a).getClass();
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        ih1.d dVarE = kh1.v.f289500a.e(deviceId);
        if (dVarE != null) {
            t0Var = dVarE.e();
        } else {
            t0Var = new t0();
            t0Var.f202593e = "null";
        }
        return t0Var.toByteArrayOrNull();
    }

    public void ZIDL_N(String str) {
        ((ah1.a1) this.f202337a).getClass();
        kh1.v vVar = kh1.v.f289500a;
        kotlin.jvm.internal.o.d(str);
        vVar.c().remove(str);
        r4.E("roam_backup_device_info", hh1.q.f261632a.c(), 1).remove(str);
    }

    public void ZIDL_O(long j16, int i16, int i17, String summary) {
        h0 h0Var = this.f202337a;
        r0 taskType = r0.a(i16);
        n0 status = i17 != 0 ? i17 != 1 ? i17 != 2 ? i17 != 3 ? i17 != 4 ? i17 != 5 ? null : n0.STATUS_DELETING : n0.STATUS_IMPORTING : n0.STATUS_RUNNING : n0.STATUS_PREPARING : n0.STATUS_ERROR : n0.STATUS_NORMAL;
        ah1.a1 a1Var = (ah1.a1) h0Var;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(taskType, "taskType");
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(summary, "summary");
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.x0(a1Var, j16, taskType, status, summary));
    }

    public void ZIDL_P(long j16, String transferStatus, int i16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(transferStatus, "transferStatus");
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.w0(a1Var, j16, transferStatus, i16));
    }

    public void ZIDL_Q(long j16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.z0(a1Var, j16));
    }

    public void ZIDL_R(byte[] bArr) throws JSONException {
        boolean z16;
        h0 h0Var = this.f202337a;
        u uVar = (u) ZidlUtil.mmpbUnSerialize(u.f202602h, bArr);
        ah1.a1 a1Var = (ah1.a1) h0Var;
        a1Var.getClass();
        ih1.c cVar = ih1.d.f270020i;
        kotlin.jvm.internal.o.d(uVar);
        ih1.d dVarA = cVar.a(uVar);
        m2.j(a1Var.f3309a, "openLocation, device=" + dVarA, null);
        JSONObject jSONObject = new JSONObject();
        if (dVarA.f270022b == ih1.g.f270036h) {
            ArrayList arrayList = (ArrayList) kh1.v.f289500a.b();
            if (arrayList.isEmpty()) {
                z16 = false;
                String str = dVarA.f270023c;
                String str2 = dVarA.f270024d;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("deviceId", dVarA.f270021a);
                jSONObject2.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str);
                jSONObject2.put("remark", str2);
                jSONObject2.put(ConstantsKinda.INTENT_LITEAPP_PATH, dVarA.f270025e);
                jSONObject2.put("connection", z16);
                jSONObject.put("portableDevice", jSONObject2);
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.o.b(((ih1.d) it.next()).f270026f, dVarA.f270026f)) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
                String str3 = dVarA.f270023c;
                String str22 = dVarA.f270024d;
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("deviceId", dVarA.f270021a);
                jSONObject22.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str3);
                jSONObject22.put("remark", str22);
                jSONObject22.put(ConstantsKinda.INTENT_LITEAPP_PATH, dVarA.f270025e);
                jSONObject22.put("connection", z16);
                jSONObject.put("portableDevice", jSONObject22);
            }
        } else {
            jSONObject.put("deviceId", dVarA.f270021a);
        }
        eh1.g.f221323a.b(jSONObject);
    }

    public void ZIDL_S() {
        ((ah1.a1) this.f202337a).getClass();
        RoamForegroundService.f87297f.a();
    }

    public void ZIDL_T() {
        ((ah1.a1) this.f202337a).getClass();
        RoamForegroundService.f87297f.b();
    }

    public void ZIDL_UV(long j16) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.n0(a1Var, j16));
    }

    public void ZIDL_V(byte[] bArr, int i16, int i17, String title) {
        h0 h0Var = this.f202337a;
        g pkg = (g) ZidlUtil.mmpbUnSerialize(g.f202439p, bArr);
        q0 state = q0.a(i16);
        r0 taskType = r0.a(i17);
        ah1.a1 a1Var = (ah1.a1) h0Var;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(pkg, "pkg");
        kotlin.jvm.internal.o.g(state, "state");
        kotlin.jvm.internal.o.g(taskType, "taskType");
        kotlin.jvm.internal.o.g(title, "title");
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.r0(pkg, taskType, a1Var, state, title));
    }

    public void ZIDL_W(long j16, int i16, String title, int i17) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(title, "title");
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.u0(a1Var, j16, i16, i17, title));
    }

    public void ZIDL_X(long j16) {
        m2.j(((ah1.a1) this.f202337a).f3309a, "resetMediaTime: pkgId=" + j16, null);
        ((rd5.t0) rd5.t0.f344539d).q(new yg1.j(j16), "RoamBackup.MediaPullObserver");
    }

    public String ZIDL_Y(String deviceId) {
        ((ah1.a1) this.f202337a).getClass();
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        com.tencent.mm.plugin.backup.roambackup.o1 o1Var = (com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class));
        o1Var.getClass();
        return o1Var.f87250i;
    }

    public void ZIDL_Z(String func, String args) {
        ah1.a1 a1Var = (ah1.a1) this.f202337a;
        a1Var.getClass();
        kotlin.jvm.internal.o.g(func, "func");
        kotlin.jvm.internal.o.g(args, "args");
        m2.j(a1Var.f3309a, "generalNotifyPc: func=" + func + ", args=" + args, null);
        ((com.tencent.mm.plugin.backup.roambackup.o1) ((tt.x) bv4.n0.c(tt.x.class))).ga(func, args);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        h0 h0Var = (h0) obj;
        this.f202337a = h0Var;
        ah1.a1 a1Var = (ah1.a1) h0Var;
        m2.j(a1Var.f3309a, " AffRoamPlatformImpl setCallback", null);
        a1Var.f3310b = this;
    }

    @Override // com.tencent.wechat.aff.affroam.g0
    public void b0(long j16, ArrayList arrayList) {
        ZIDL_AX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    @Override // com.tencent.wechat.aff.affroam.g0
    public void c0(long j16, t0 t0Var, boolean z16) {
        ZIDL_IX(this.nativeHandler, j16, t0Var.toByteArrayOrNull(), z16);
    }

    @Override // com.tencent.wechat.aff.affroam.g0
    public void u(long j16, String str) {
        ZIDL_UX(this.nativeHandler, j16, str);
    }
}
