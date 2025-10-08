package ka2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.plugin.finder.live.view.FinderLiveShadeView;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.h0;
import ph5.n0;
import q92.b0;
import r82.o2;
import wa2.l0;
import wa2.m0;
import wa2.o0;
import wq4.pz3;
import y62.k5;
import yc2.a4;
import yc2.p0;
import yc2.q3;
import zd2.d4;
import zd2.p2;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class w extends i implements o0, m0 {

    /* renamed from: p */
    public final aj0.c f287993p;

    /* renamed from: q */
    public final ViewGroup f287994q;

    /* renamed from: r */
    public boolean f287995r;

    /* renamed from: s */
    public boolean f287996s;

    /* renamed from: t */
    public final oh5.g f287997t;

    /* renamed from: u */
    public final oh5.g f287998u;

    /* renamed from: v */
    public final oh5.g f287999v;

    /* renamed from: w */
    public final oh5.g f288000w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ViewGroup root, aj0.c statusMonitor, FinderLiveShadeView shadeView, ViewGroup viewGroup) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(shadeView, "shadeView");
        this.f287993p = statusMonitor;
        this.f287994q = viewGroup;
        this.f287997t = oh5.h.a(new v(this));
        this.f287998u = oh5.h.a(new f(this));
        this.f287999v = oh5.h.a(new b(this));
        this.f288000w = oh5.h.a(new c(root, this));
        m2.j("FinderLiveMicCoverPlugin", "FinderLiveMicCoverPlugin init", null);
        Context context = root.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Intent intent = ((Activity) context).getIntent();
        if (intent != null) {
            long longExtra = intent.getLongExtra("CURRENT_FEED_ID", 0L);
            m2.j("FinderLiveMicCoverPlugin", "feedId: " + longExtra, null);
            if (longExtra == 0 || !((x0) P0(x0.class)).S3()) {
                return;
            }
            k62.a aVar = !k62.c.f286602a.a(longExtra) ? null : (k62.a) k62.c.f286603b.remove(Long.valueOf(longExtra));
            if (aVar != null) {
                m2.j("FinderLiveMicCoverPlugin", "applyFeedData: " + aVar.f286600d.size(), null);
                ((p2) P0(p2.class)).f443995y = aVar.f286599c;
                ((p2) P0(p2.class)).f443994x = aVar.f286597a;
                ((p2) P0(p2.class)).f443996z = aVar.f286598b;
                ((d4) P0(d4.class)).A.clear();
                Collection collectionValues = aVar.f286600d.values();
                kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                Iterator it = ((ArrayList) n0.T(collectionValues)).iterator();
                while (it.hasNext()) {
                    xd2.p pVar = (xd2.p) it.next();
                    if (!kotlin.jvm.internal.o.b(((v0) P0(v0.class)).f444185n, pVar.f422721c)) {
                        if (pVar.f422726h) {
                            List list = ((d4) P0(d4.class)).f443706s;
                            if (list != null) {
                                list.add(pVar);
                            }
                        } else {
                            List list2 = ((d4) P0(d4.class)).f443714w;
                            if (list2 != null) {
                                list2.add(pVar);
                            }
                        }
                        ((d4) P0(d4.class)).z4(pVar);
                    }
                }
                k0.notifySEIMicUserChange$default(R0(), aVar.f286598b, aVar.f286597a, aVar.f286599c, true, null, 16, null);
                k62.c cVar = k62.c.f286602a;
                Map channelMap = k62.c.f286603b;
                kotlin.jvm.internal.o.f(channelMap, "channelMap");
                h0.z(channelMap.keySet(), new k62.b(Long.valueOf(longExtra)));
                Map ktvChannelMap = k62.c.f286604c;
                kotlin.jvm.internal.o.f(ktvChannelMap, "ktvChannelMap");
                h0.z(ktvChannelMap.keySet(), new k62.b(Long.valueOf(longExtra)));
                Map ktvSurfaceTextureMap = k62.c.f286605d;
                kotlin.jvm.internal.o.f(ktvSurfaceTextureMap, "ktvSurfaceTextureMap");
                h0.z(ktvSurfaceTextureMap.keySet(), new k62.b(Long.valueOf(longExtra)));
                x1().w(null, ((p2) P0(p2.class)).f443988r);
            }
        }
    }

    public final void A1(boolean z16) {
        ArrayList arrayListU = x1().u();
        if (arrayListU != null) {
            Iterator it = arrayListU.iterator();
            while (it.hasNext()) {
                ((l0) it.next()).k(z16);
            }
        }
    }

    public final void B1() {
        Iterator it = ((q92.a) x1()).u().iterator();
        while (it.hasNext()) {
            ((l0) it.next()).e();
        }
    }

    @Override // wa2.m0
    public i C(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        return W0(modelClass);
    }

    public final void C1() {
        String str;
        q92.a aVar = (q92.a) x1();
        for (l0 l0Var : aVar.u()) {
            p2 p2Var = (p2) aVar.f333874a.P0(p2.class);
            gb2.m mVar = (gb2.m) l0Var;
            xd2.p curBindLinkMicUser = mVar.getCurBindLinkMicUser();
            if (curBindLinkMicUser == null || (str = curBindLinkMicUser.f422719a) == null) {
                str = "";
            }
            l92.f fVarF3 = p2Var.F3(str, k4.f304092a.A1());
            if (fVarF3 != null) {
                mVar.f(fVarF3.f296828a, fVarF3.f296829b, fVarF3.f296830c);
            }
        }
    }

    @Override // aj0.a
    public void D0(LinkedHashMap micUserMap) {
        kotlin.jvm.internal.o.g(micUserMap, "micUserMap");
        k5 k5Var = (k5) T0(k5.class);
        if (k5Var != null) {
            k5Var.U3(micUserMap);
        }
        x1().w(micUserMap, ((p2) P0(p2.class)).f443988r);
        if (micUserMap.get(((v0) P0(v0.class)).k5()) == null) {
            ((d4) P0(d4.class)).f443693h = false;
        }
    }

    public final void D1(String source) {
        kotlin.jvm.internal.o.g(source, "source");
        m2.j("FinderLiveMicCoverPlugin", "notifyUpdateMicSeatInfo: ".concat(source), null);
        ld2.u.e(this, p1.f293216c, null, new g(this, null), 2, null);
    }

    public final void E1(boolean z16) {
        ae2.i iVar;
        if (((x0) P0(x0.class)).N3() && (iVar = ((ae2.g) P0(ae2.g.class)).f2613n) != null && kotlin.jvm.internal.o.b(iVar.c(), ((v0) P0(v0.class)).k5())) {
            pz3 pz3Var = iVar.f2629c;
            boolean z17 = false;
            if (pz3Var != null && pz3Var.f407821h == z16) {
                z17 = true;
            }
            if (z17) {
                return;
            }
            synchronized (pz3Var) {
                pz3 pz3Var2 = iVar.f2629c;
                if (pz3Var2 != null) {
                    pz3Var2.f407821h = z16;
                }
            }
        }
    }

    public final void F1(String userId, boolean z16) {
        kotlin.jvm.internal.o.g(userId, "userId");
        x1().i(userId, z16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object G1(java.util.HashMap r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.w.G1(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object H1(java.util.LinkedList r23, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.w.H1(java.util.LinkedList, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // wa2.o0
    public void I() {
        LiveRoomControllerStore liveRoomControllerStore = U0().f422692f;
        kotlin.jvm.internal.o.g(liveRoomControllerStore, "<this>");
        d72.y.f208552a.i(liveRoomControllerStore, new h72.i(liveRoomControllerStore));
    }

    public final void I1(String str) {
        x1().g(str);
    }

    @Override // wa2.m0
    public void J(int i16) throws JSONException {
        if (i16 == 10001) {
            bv4.m mVarC = bv4.n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0 p0Var = (p0) mVarC;
            q3 q3Var = q3.f434359j2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
            return;
        }
        if (i16 != 10002) {
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        p0 p0Var2 = (p0) mVarC2;
        q3 q3Var2 = q3.f434356h2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", 2);
        jSONObject2.put("pos", 3);
        p0.Ma(p0Var2, q3Var2, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // wa2.m0
    public wa2.n0 K() {
        return wa2.n0.f390170d;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        super.K0(i16);
        StringBuilder sb6 = new StringBuilder("setVisible: ");
        sb6.append(i16);
        sb6.append(", rootVisibility: ");
        ViewGroup viewGroup = this.f3734d;
        sb6.append(viewGroup.getVisibility());
        sb6.append(" alpha: ");
        sb6.append(viewGroup.getAlpha());
        m2.j("FinderLiveMicCoverPlugin", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0047  */
    @Override // wa2.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(xd2.p r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.w.L(xd2.p):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0013  */
    @Override // wa2.o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object M(java.util.HashMap r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.w.M(java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00b6  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ka2.w.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        K0(8);
        x1();
        m2.j("FinderLiveMicCoverPlugin", "unMount", null);
    }

    @Override // wa2.o0
    public void R(int i16) {
        Object next;
        List list = ((d4) P0(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (x8.D0(((xd2.p) next).f422719a, ((v0) P0(v0.class)).k5())) {
                    break;
                }
            }
        }
        if ((next != null) || k4.f304092a.A1() || ((v0) P0(v0.class)).Q) {
            return;
        }
        a4 a4Var = a4.f433754z;
        m2.j("FinderLiveMicReportUtil", "reportLink21084 action: 23", null);
        bv4.m mVarC = bv4.n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Xd((p0) mVarC, a4Var, null, 0, 6, null);
        aj0.b bVar = aj0.b.G3;
        Bundle bundle = new Bundle();
        bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", i16);
        bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_SOURCE", 2);
        this.f287993p.statusChange(bVar, bundle);
    }

    @Override // wa2.m0
    public ViewGroup T() {
        return this.f287994q;
    }

    @Override // wa2.o0
    public boolean V() {
        return false;
    }

    @Override // wa2.m0
    public wa2.k0 Y() {
        return v1();
    }

    @Override // wa2.o0
    public void Z() {
        boolean zB1 = k4.f304092a.B1();
        aj0.c cVar = this.f287993p;
        if (zB1) {
            aj0.b bVar = aj0.b.T3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", true);
            cVar.statusChange(bVar, bundle);
        } else {
            aj0.c.e(cVar, aj0.b.f3834x0, null, 2, null);
        }
        E1(false);
    }

    @Override // wa2.o0
    public kotlinx.coroutines.x0 a() {
        return R0().getViewScope();
    }

    @Override // wa2.o0
    public n92.b b() {
        return (n92.b) T0(o2.class);
    }

    @Override // wa2.o0
    public void f(l92.a micCoverData) {
        kotlin.jvm.internal.o.g(micCoverData, "micCoverData");
        if (v1().u()) {
            x1().f(micCoverData);
        }
    }

    @Override // wa2.m0
    public void f0(int i16) throws JSONException {
        if (i16 == 10001) {
            bv4.m mVarC = bv4.n0.c(p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            p0 p0Var = (p0) mVarC;
            q3 q3Var = q3.f434359j2;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
            return;
        }
        if (i16 != 10002) {
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        p0 p0Var2 = (p0) mVarC2;
        q3 q3Var2 = q3.f434356h2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", 1);
        jSONObject2.put("pos", 3);
        p0.Ma(p0Var2, q3Var2, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
    }

    @Override // wa2.o0
    public void i0() {
        boolean zB1 = k4.f304092a.B1();
        aj0.c cVar = this.f287993p;
        if (zB1) {
            aj0.b bVar = aj0.b.T3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_AUDIO_MODE", false);
            cVar.statusChange(bVar, bundle);
        } else {
            aj0.c.e(cVar, aj0.b.f3840y0, null, 2, null);
        }
        E1(true);
    }

    @Override // wa2.o0
    public Object j0(l92.a aVar, String str, Continuation continuation) {
        m2.j("FinderLiveMicCoverPlugin", "opChangeTagName newTagName: " + str + " micCoverData: " + aVar, null);
        int i16 = aVar.f296807b.f296835e;
        HashMap mapI3 = ((p2) P0(p2.class)).I3();
        mapI3.put(new Integer(i16), str);
        return G1(mapI3, continuation);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // wa2.m0
    public LiveRoomController l(Class ctrl) {
        kotlin.jvm.internal.o.g(ctrl, "ctrl");
        return T0(ctrl);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        x1().h();
        t1();
        p2 p2Var = (p2) P0(p2.class);
        p2Var.f443980g.observe(this, new p.c(this));
        ld2.u.n(this, null, null, new h(this, null), 3, null);
    }

    @Override // wa2.m0
    public aj0.c n() {
        return this.f106920g;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        Object next;
        Object next2;
        if (k4.f304092a.B1() && ((d4) P0(d4.class)).M3().f422741w != 1) {
            List list = ((d4) P0(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((xd2.p) next).f422741w == 1) {
                            break;
                        }
                    }
                }
            }
            xd2.p pVar = (xd2.p) next;
            if (pVar != null) {
                int i16 = ((d4) P0(d4.class)).M3().f422741w;
                ArrayList arrayList = ki0.v.f289678a.f289679a;
                kotlin.jvm.internal.o.f(arrayList, "getRemoteUserConfigList(...)");
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    String str = ((ki0.t) next2).f289670d;
                    if (kotlin.jvm.internal.o.b(str, str)) {
                        break;
                    }
                }
                ki0.t tVar = (ki0.t) next2;
                if (tVar != null) {
                    tVar.f289677n = i16;
                }
                pVar.f422741w = i16;
            }
            m2.j("FinderLiveMicCoverPlugin", "checkReplaceAnchorToFirstPos", null);
            ((d4) P0(d4.class)).M3().f422741w = 1;
            ki0.w wVar = ki0.v.f289678a;
            int size = wVar.f289679a.size();
            wVar.f289680b = 1;
            wVar.f289681c = size;
            D1("checkOnVoiceRoomUpdate");
        }
    }

    public void t1() {
        ei0.v0 v0VarY0 = Y0();
        th0.q qVar = v0VarY0 instanceof th0.q ? (th0.q) v0VarY0 : null;
        if (qVar != null) {
            k0.notifySEIMicUserChange$default(R0(), qVar.I1, qVar.H(), qVar.S0(), true, null, 16, null);
        } else {
            k0.notifySEIMicUserChange$default(R0(), R0().getFullSEIData(), R0().getCurrentMicData(), R0().getAnchorSEIMsg(), true, null, 16, null);
        }
    }

    public final ViewGroup u1() {
        l0 l0VarD = ((q92.a) x1()).d(((x0) P0(x0.class)).f444316p.f411178n);
        if (l0VarD != null) {
            return l0VarD.getAnchorAudioModeLayout();
        }
        return null;
    }

    public final y v1() {
        return (y) this.f287999v.getValue();
    }

    public final View w1() {
        return x1().k();
    }

    public final q92.b x1() {
        q92.b bVar = ((x0) P0(x0.class)).S3() ? (q92.l0) ((oh5.n) this.f287997t).getValue() : (b0) ((oh5.n) this.f287998u).getValue();
        bVar.n(this.f287995r, this.f287996s);
        return bVar;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        K0(0);
        m2.j("FinderLiveMicCoverPlugin", "mount: " + u0(), null);
        ld2.u.n(this, null, null, new e(this, null), 3, null);
    }

    public final cb2.m y1(String sdkUserId) {
        l0 l0Var;
        b92.n0 n0VarF;
        kotlin.jvm.internal.o.g(sdkUserId, "sdkUserId");
        if (((x0) P0(x0.class)).N3() && (n0VarF = ((q92.l0) ((oh5.n) this.f287997t).getValue()).A().f()) != null && n0VarF.isAttachedToWindow()) {
            int childCount = n0VarF.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                KeyEvent.Callback childAt = n0VarF.getChildAt(i16);
                if (childAt instanceof gb2.m) {
                    xd2.p curBindLinkMicUser = ((gb2.m) childAt).getCurBindLinkMicUser();
                    if (kotlin.jvm.internal.o.b(curBindLinkMicUser != null ? curBindLinkMicUser.f422719a : null, sdkUserId)) {
                        l0Var = (l0) childAt;
                        break;
                    }
                }
            }
            l0Var = null;
        } else {
            l0Var = null;
        }
        m2.j("FinderLiveMicCoverPlugin", "getMicGiftCallback ktvcallback sdkUserId: " + sdkUserId + " callback: " + l0Var, null);
        if (l0Var != null) {
            return l0Var;
        }
        l0 l0VarD = ((q92.a) x1()).d(sdkUserId);
        if (l0VarD != null) {
            return l0VarD.getMicGiftCallback();
        }
        return null;
    }

    public final void z1(boolean z16, boolean z17) {
        ArrayList arrayListU = x1().u();
        if (arrayListU != null) {
            Iterator it = arrayListU.iterator();
            while (it.hasNext()) {
                ((l0) it.next()).b(z16, z17);
            }
        }
    }
}
