package re2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import md2.k4;
import org.json.JSONException;
import org.json.JSONObject;
import qe2.z2;
import rg0.j1;
import wq4.fl6;
import wq4.or1;
import wq4.tr1;
import yc2.c4;
import yc2.p0;
import zd2.v0;

/* loaded from: classes3.dex */
public final class f extends g62.b implements u0 {

    /* renamed from: q, reason: collision with root package name */
    public final aj0.c f344582q;

    /* renamed from: r, reason: collision with root package name */
    public final x0 f344583r;

    /* renamed from: s, reason: collision with root package name */
    public q2 f344584s;

    /* renamed from: t, reason: collision with root package name */
    public final c0 f344585t;

    /* renamed from: u, reason: collision with root package name */
    public a f344586u;

    /* renamed from: v, reason: collision with root package name */
    public c0 f344587v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f344588w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f344582q = statusMonitor;
        this.f344583r = y0.b();
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f344586u = new s(context, S0(), statusMonitor);
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236193p;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        c0 c0Var = new c0(false, root, frameBubbleContentLayout, (MMActivity) context2, this.f344586u);
        this.f344585t = c0Var;
        this.f344587v = c0Var;
        a aVar = this.f344586u;
        if (aVar != null) {
            ((s) aVar).n(c0Var);
        }
        if (statusMonitor.getLiveRole() == 0) {
            View viewFindViewById = root.findViewById(R.id.f41244f84);
            if (viewFindViewById != null) {
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(viewFindViewById, "finder_live_lottery_bubble");
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(viewFindViewById, 40, 25561);
            }
            View viewFindViewById2 = root.findViewById(R.id.cjn);
            if (viewFindViewById2 != null) {
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).pe(viewFindViewById2, "finder_live_lottery_bubble");
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).ae(viewFindViewById2, 8, 25561);
            }
        }
        m2.j("FinderLiveLotteryBubblePlugin", "enable :" + ((z2) P0(z2.class)).f336343q, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0(java.util.LinkedHashMap r23) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: re2.f.D0(java.util.LinkedHashMap):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (k()) {
            if (w1()) {
                c0 c0Var = this.f344587v;
                View viewQ = c0Var != null ? c0Var.q() : null;
                if (viewQ != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList);
                    ie0.a.d(viewQ, arrayList.toArray(), "com/tencent/mm/plugin/finder/lottery/bubble/FinderLiveLotteryBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewQ.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(viewQ, "com/tencent/mm/plugin/finder/lottery/bubble/FinderLiveLotteryBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.f106922i = i16;
                return;
            }
            if (((l44.a0) n0.c(l44.a0.class)).isTeenMode()) {
                this.f3734d.setVisibility(8);
                m2.s("FinderLiveLotteryBubblePlugin", "setVisible return for isTeenMode", null);
                return;
            }
            View viewS1 = s1();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(viewS1, arrayList2.toArray(), "com/tencent/mm/plugin/finder/lottery/bubble/FinderLiveLotteryBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS1.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewS1, "com/tencent/mm/plugin/finder/lottery/bubble/FinderLiveLotteryBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        super.K0(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws JSONException {
        String string;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 7) {
            if (iOrdinal == 27) {
                a aVar = this.f344586u;
                if (aVar != null) {
                    ((s) aVar).onDetach();
                    return;
                }
                return;
            }
            if (iOrdinal == 147) {
                x1("FINDER_LIVE_LOTTERY_UPDATE");
                y1();
                return;
            }
            if (iOrdinal == 149) {
                v1();
                return;
            }
            if (iOrdinal != 179) {
                switch (iOrdinal) {
                    case 141:
                        x1("FINDER_LIVE_CREATE_LOTTERY_SUCCESS");
                        y1();
                        break;
                    case TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS /* 142 */:
                        x1("FINDER_LIVE_CANCEL_LOTTERY_SUCCESS");
                        y1();
                        break;
                    case TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER /* 143 */:
                        xd2.x xVar = ((z2) P0(z2.class)).f336339m;
                        boolean z16 = xVar != null && xVar.f422775a == 4;
                        m2.j("FinderLiveLotteryBubblePlugin", "FINDER_LIVE_LOTTERY_BUBBLE_SHOW  isCancel: " + z16 + " getVisible: " + u0() + " cacheVisibility:false,screenclear:" + ((v0) P0(v0.class)).D1, null);
                        x1("FINDER_LIVE_LOTTERY_BUBBLE_SHOW cacheVisibility:false");
                        if (u0() != 0 && !z16) {
                            K0(0);
                            c0 c0Var = this.f344587v;
                            if (c0Var != null) {
                                c0Var.v();
                            }
                        }
                        if (this.f344582q.getLiveRole() == 0) {
                            xd2.x xVar2 = ((z2) P0(z2.class)).f336339m;
                            tr1 tr1Var = xVar2 != null ? xVar2.f422778d : null;
                            JSONObject jSONObject = new JSONObject();
                            if (tr1Var == null || (string = tr1Var.getString(0)) == null) {
                                string = "";
                            }
                            jSONObject.put("lotteryid", string);
                            a aVar2 = this.f344586u;
                            jSONObject.put("is_flash_pic", (aVar2 == null || !((s) aVar2).k()) ? 0 : 1);
                            bv4.m mVarC = n0.c(p0.class);
                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                            p0.Md((p0) mVarC, c4.f433780e, "", null, 0, jSONObject, 12, null);
                            break;
                        }
                        break;
                    case 144:
                        m2.j("FinderLiveLotteryBubblePlugin", "FINDER_LIVE_LOTTERY_BUBBLE_HIDE cacheVisibility:false,screenclear:" + ((v0) P0(v0.class)).D1, null);
                        x1("FINDER_LIVE_LOTTERY_BUBBLE_HIDE cacheVisibility:false");
                        K0(8);
                        c0 c0Var2 = this.f344587v;
                        if (c0Var2 != null) {
                            c0Var2.u();
                            break;
                        }
                        break;
                }
            }
        }
        if (((v0) P0(v0.class)).W4() && this.f344588w) {
            m2.j("FinderLiveLotteryBubblePlugin", "auto show lottery", null);
            a aVar3 = this.f344586u;
            if (aVar3 != null) {
                s sVar = (s) aVar3;
                k4 k4Var = k4.f304092a;
                tb2.e eVar = sVar.f344604e;
                Context context = sVar.f344603d;
                String string2 = context.getString(R.string.f47712ec5);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                String string3 = context.getString(R.string.f47710ec3);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                if (k4Var.D(context, eVar, string2, string3, new l(sVar))) {
                    return;
                }
                sVar.e();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        Intent intent;
        StringBuilder sb6 = new StringBuilder("unMount ");
        sb6.append(hashCode());
        sb6.append(" presenter is empty:");
        sb6.append(this.f344586u == null);
        sb6.append(",viewCallback is empty:");
        sb6.append(this.f344587v == null);
        m2.j("FinderLiveLotteryBubblePlugin", sb6.toString(), null);
        super.O0();
        a aVar = this.f344586u;
        if (aVar != null) {
            ((s) aVar).onDetach();
        }
        c0 c0Var = this.f344587v;
        if (c0Var != null) {
            c0Var.u();
        }
        K0(8);
        this.f344587v = null;
        j1.d().s(30, this);
        q2 q2Var = this.f344584s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        if (this.f344588w) {
            Context context = this.f3734d.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (intent = activity.getIntent()) != null) {
                intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
            this.f344588w = false;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void h1(n1 n1Var, boolean z16) {
        m2.j("FinderLiveLotteryBubblePlugin", "#onSceneEnd MMFunc_FinderFollow,isFollow:" + z16, null);
        if (k4.f304092a.A1() || ((zd2.d) P0(zd2.d.class)).f443676f || !((zd2.d) P0(zd2.d.class)).A3()) {
            return;
        }
        v1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (k4.f304092a.A1()) {
            return;
        }
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 30 && i16 == 0 && i17 == 0) {
            m2.j("FinderLiveLotteryBubblePlugin", "#onSceneEnd MMFunc_VerifyUser", null);
            com.tencent.mm.network.v0 reqResp = n1Var.getReqResp();
            com.tencent.mm.modelbase.o oVar = reqResp instanceof com.tencent.mm.modelbase.o ? (com.tencent.mm.modelbase.o) reqResp : null;
            Object obj = oVar != null ? oVar.f66621b.f66604a : null;
            fl6 fl6Var = obj instanceof fl6 ? (fl6) obj : null;
            if (fl6Var != null && ((zd2.d) P0(zd2.d.class)).f443676f && kotlin.jvm.internal.o.b(fl6Var.f399155d, ((zd2.d) P0(zd2.d.class)).f443677g)) {
                v1();
            }
        }
    }

    public final void t1() {
        tr1 tr1Var;
        tr1 tr1Var2;
        if (k4.f304092a.A1() || !((v0) P0(v0.class)).W4()) {
            return;
        }
        xd2.x xVar = ((z2) P0(z2.class)).f336345s;
        boolean z16 = false;
        String string = (xVar == null || (tr1Var2 = xVar.f422778d) == null) ? null : tr1Var2.getString(0);
        xd2.x xVar2 = ((z2) P0(z2.class)).f336339m;
        if (string == null || string.length() == 0) {
            return;
        }
        if (kotlin.jvm.internal.o.b(string, (xVar2 == null || (tr1Var = xVar2.f422778d) == null) ? null : tr1Var.getString(0))) {
            if (xVar2 != null && xVar2.f422775a == 1) {
                z16 = true;
            }
            if (z16) {
                u1();
                z2 z2Var = (z2) P0(z2.class);
                z2Var.f336345s = null;
                m2.j("MMFinder.LiveLotterySlice", "resetCacheLotteryInfo:" + z2Var.f336345s, null);
            }
        }
    }

    @Override // aj0.a
    public int u0() {
        View viewS1;
        if (!w1()) {
            return s1().getVisibility();
        }
        c0 c0Var = this.f344587v;
        if (c0Var == null || (viewS1 = c0Var.q()) == null) {
            viewS1 = s1();
        }
        return viewS1.getVisibility();
    }

    public final void u1() {
        k0 k0VarR0 = R0();
        String string = a3.f181960a.getResources().getString(R.string.dot);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        k0VarR0.showCenterCustomizeToast(string, R.raw.icons_outlined_done);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Md((p0) mVarC, c4.f433791s, null, null, 0, null, 28, null);
    }

    public final void v1() {
        tr1 tr1Var;
        or1 or1Var;
        xd2.x xVar = ((z2) P0(z2.class)).f336339m;
        Integer numValueOf = (xVar == null || (tr1Var = xVar.f422778d) == null || (or1Var = (or1) tr1Var.getCustom(5)) == null) ? null : Integer.valueOf(or1Var.getInteger(0));
        m2.j("FinderLiveLotteryBubblePlugin", "#finallyRequestAttendLotteryWithFollowOrReserveCondition begin , lotteryAttendType: " + numValueOf, null);
        if ((numValueOf == null || numValueOf.intValue() != 4) && ((numValueOf == null || numValueOf.intValue() != 5) && (numValueOf == null || numValueOf.intValue() != 6))) {
            m2.j("FinderLiveLotteryBubblePlugin", "#finallyRequestAttendLotteryWithFollowOrReserveCondition Condition not invalid ", null);
            return;
        }
        q2 q2Var = this.f344584s;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f344584s = kotlinx.coroutines.l.d(this.f344583r, null, null, new c(numValueOf, this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean w1() {
        /*
            r7 = this;
            java.lang.Class<zd2.d4> r0 = zd2.d4.class
            androidx.lifecycle.c1 r1 = r7.P0(r0)
            zd2.d4 r1 = (zd2.d4) r1
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r1 = r1.B
            java.lang.Object r1 = r1.getValue()
            l92.c r1 = (l92.c) r1
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L52
            int r4 = r1.f296819c
            if (r4 != r2) goto L52
            java.util.LinkedList r1 = r1.f296817a
            java.util.Iterator r1 = r1.iterator()
        L1e:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L42
            java.lang.Object r4 = r1.next()
            r5 = r4
            l92.a r5 = (l92.a) r5
            java.lang.String r5 = r5.b()
            java.lang.Class<zd2.x0> r6 = zd2.x0.class
            androidx.lifecycle.c1 r6 = r7.P0(r6)
            zd2.x0 r6 = (zd2.x0) r6
            wq4.tz3 r6 = r6.f444316p
            java.lang.String r6 = r6.f411178n
            boolean r5 = kotlin.jvm.internal.o.b(r5, r6)
            if (r5 == 0) goto L1e
            goto L43
        L42:
            r4 = 0
        L43:
            l92.a r4 = (l92.a) r4
            if (r4 == 0) goto L52
            l92.h r1 = r4.f296807b
            if (r1 == 0) goto L52
            r4 = 2
            int r1 = r1.f296837g
            if (r1 != r4) goto L52
            r1 = r2
            goto L53
        L52:
            r1 = r3
        L53:
            if (r1 != 0) goto L71
            androidx.lifecycle.c1 r0 = r7.P0(r0)
            zd2.d4 r0 = (zd2.d4) r0
            boolean r0 = r0.m4()
            if (r0 != 0) goto L71
            java.lang.Class<zd2.p2> r0 = zd2.p2.class
            androidx.lifecycle.c1 r0 = r7.P0(r0)
            zd2.p2 r0 = (zd2.p2) r0
            boolean r0 = r0.P3()
            if (r0 == 0) goto L70
            goto L71
        L70:
            r2 = r3
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: re2.f.w1():boolean");
    }

    public final void x1(String str) {
        xd2.x xVar = ((z2) P0(z2.class)).f336339m;
        if ((xVar != null ? xVar.f422778d : null) == null) {
            m2.j("FinderLiveLotteryBubblePlugin", str + " lotteryInfo is empty!", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        Intent intent;
        StringBuilder sb6 = new StringBuilder("mount ");
        sb6.append(hashCode());
        sb6.append(" presenter is empty:");
        sb6.append(this.f344586u == null);
        sb6.append(",viewCallback is empty:");
        sb6.append(this.f344587v == null);
        Integer numValueOf = null;
        m2.j("FinderLiveLotteryBubblePlugin", sb6.toString(), null);
        super.y0();
        a aVar = this.f344586u;
        ViewGroup viewGroup = this.f3734d;
        if (aVar == null || this.f344587v == null) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f344586u = new s(context, S0(), this.f344582q);
            ViewGroup viewGroup2 = this.f3734d;
            FrameBubbleContentLayout frameBubbleContentLayout = this.f236193p;
            Context context2 = viewGroup2.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f344587v = new c0(false, viewGroup2, frameBubbleContentLayout, (MMActivity) context2, this.f344586u);
        }
        a aVar2 = this.f344586u;
        if (aVar2 != null) {
            c0 c0Var = this.f344587v;
            kotlin.jvm.internal.o.d(c0Var);
            ((s) aVar2).n(c0Var);
        }
        j1.d().a(30, this);
        Context context3 = viewGroup.getContext();
        Activity activity = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity != null && (intent = activity.getIntent()) != null) {
            numValueOf = Integer.valueOf(intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0));
        }
        if (numValueOf != null && numValueOf.intValue() == 12) {
            this.f344588w = true;
        }
    }

    public final void y1() {
        ah0.v.V(new e(this));
    }
}
