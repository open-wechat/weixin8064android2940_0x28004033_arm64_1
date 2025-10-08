package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import com.tencent.mm.plugin.finder.live.util.FinderLivePushReplaceLayout;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.a21;
import wq4.it1;
import wq4.jp1;
import wq4.k52;
import wq4.ms0;
import wq4.nf1;
import wq4.nx3;
import wq4.p72;
import wq4.py1;
import wq4.u91;
import wq4.v91;
import wq4.w91;
import wq4.x91;

/* loaded from: classes.dex */
public final class l3 extends i implements com.tencent.mm.modelbase.u0 {
    public final TextView A;
    public final View B;
    public final TextView C;
    public final View D;
    public final TextView E;
    public final View F;
    public final ImageView G;
    public final TextView H;
    public final TextView I;

    /* renamed from: J */
    public final View f107263J;
    public final TextView K;
    public final FinderLivePushReplaceLayout L;
    public final oh5.g M;
    public final oh5.g N;
    public boolean P;
    public int Q;
    public long R;
    public xd2.b S;
    public FinderObject T;
    public com.tencent.mm.plugin.finder.live.widget.ku U;
    public com.tencent.mm.plugin.finder.live.widget.x7 V;
    public com.tencent.mm.plugin.finder.live.widget.rt W;
    public com.tencent.mm.plugin.finder.live.widget.st X;

    /* renamed from: p */
    public final aj0.c f107264p;

    /* renamed from: q */
    public final TextView f107265q;

    /* renamed from: r */
    public final TextView f107266r;

    /* renamed from: s */
    public final ViewGroup f107267s;

    /* renamed from: t */
    public final ImageView f107268t;

    /* renamed from: u */
    public final View f107269u;

    /* renamed from: v */
    public final TextView f107270v;

    /* renamed from: w */
    public final LinearLayout f107271w;

    /* renamed from: x */
    public final TextView f107272x;

    /* renamed from: y */
    public final View f107273y;

    /* renamed from: z */
    public final ImageView f107274z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(ViewGroup root, aj0.c statueMonitor) {
        super(root, statueMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statueMonitor, "statueMonitor");
        this.f107264p = statueMonitor;
        View viewFindViewById = root.findViewById(R.id.i5j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = root.findViewById(R.id.i4w);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f107265q = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.if_);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f107266r = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.i66);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f107267s = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.aac);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f107268t = imageView;
        View viewFindViewById6 = root.findViewById(R.id.tg);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f107269u = viewFindViewById6;
        View viewFindViewById7 = root.findViewById(R.id.i53);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        View viewFindViewById8 = root.findViewById(R.id.tcs);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f107270v = (TextView) viewFindViewById8;
        View viewFindViewById9 = root.findViewById(R.id.i56);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f107271w = (LinearLayout) viewFindViewById9;
        View viewFindViewById10 = root.findViewById(R.id.i55);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f107272x = (TextView) viewFindViewById10;
        View viewFindViewById11 = root.findViewById(R.id.gqg);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f107273y = viewFindViewById11;
        View viewFindViewById12 = root.findViewById(R.id.s2a);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f107274z = (ImageView) viewFindViewById12;
        View viewFindViewById13 = root.findViewById(R.id.rbz);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.A = (TextView) viewFindViewById13;
        this.B = root.findViewById(R.id.r8x);
        this.C = (TextView) root.findViewById(R.id.ru1);
        this.D = root.findViewById(R.id.ru2);
        this.E = (TextView) root.findViewById(R.id.rbx);
        View viewFindViewById14 = root.findViewById(R.id.ur);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.F = viewFindViewById14;
        View viewFindViewById15 = root.findViewById(R.id.us);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.G = (ImageView) viewFindViewById15;
        View viewFindViewById16 = root.findViewById(R.id.uu);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.H = (TextView) viewFindViewById16;
        View viewFindViewById17 = root.findViewById(R.id.ut);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.I = (TextView) viewFindViewById17;
        View viewFindViewById18 = root.findViewById(R.id.th);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        View viewFindViewById19 = root.findViewById(R.id.sc9);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.f107263J = viewFindViewById19;
        View viewFindViewById20 = root.findViewById(R.id.sc_);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.K = (TextView) viewFindViewById20;
        View viewFindViewById21 = root.findViewById(R.id.sc8);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.L = (FinderLivePushReplaceLayout) viewFindViewById21;
        this.M = oh5.h.a(new k1(root));
        this.N = oh5.h.a(new l1(root));
        this.Q = -1;
        com.tencent.mm.ui.oj.o0(((TextView) viewFindViewById).getPaint(), 0.8f);
        imageView.setImageDrawable(com.tencent.mm.ui.gk.e(root.getContext(), R.raw.icons_filled_close, -1));
        imageView.setOnClickListener(new b1(this));
        ((ViewGroup) viewFindViewById7).setOnClickListener(new c1(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object t1(com.tencent.mm.plugin.finder.live.plugin.l3 r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof com.tencent.mm.plugin.finder.live.plugin.r1
            if (r0 == 0) goto L16
            r0 = r8
            com.tencent.mm.plugin.finder.live.plugin.r1 r0 = (com.tencent.mm.plugin.finder.live.plugin.r1) r0
            int r1 = r0.f108042g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f108042g = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.live.plugin.r1 r0 = new com.tencent.mm.plugin.finder.live.plugin.r1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f108040e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f108042g
            java.lang.Class<y62.e1> r3 = y62.e1.class
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L2f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L70
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            java.lang.Object r6 = r0.f108039d
            com.tencent.mm.plugin.finder.live.plugin.l3 r6 = (com.tencent.mm.plugin.finder.live.plugin.l3) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L3f:
            kotlin.ResultKt.throwOnFailure(r8)
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r8 = r6.T0(r3)
            y62.e1 r8 = (y62.e1) r8
            if (r8 == 0) goto L72
            r0.f108039d = r6
            r0.f108042g = r5
            java.lang.Object r8 = r8.P3(r7, r0)
            if (r8 != r1) goto L55
            goto L74
        L55:
            wq4.hp1 r8 = (wq4.hp1) r8
            if (r8 == 0) goto L72
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r6 = r6.T0(r3)
            y62.e1 r6 = (y62.e1) r6
            if (r6 == 0) goto L72
            r7 = 0
            r0.f108039d = r7
            r0.f108042g = r4
            r7 = 0
            r2 = 8
            java.lang.Object r8 = r6.O3(r8, r7, r2, r0)
            if (r8 != r1) goto L70
            goto L74
        L70:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
        L72:
            oh5.f0 r1 = oh5.f0.f319900a
        L74:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.l3.t1(com.tencent.mm.plugin.finder.live.plugin.l3, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void u1(l3 l3Var, boolean z16, boolean z17, boolean z18, boolean z19, di5.p pVar) {
        l3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "[setLongFeedGen] needDanmu = " + z16 + ", onlyMember = " + z17 + ",genHighlight = " + z18 + ", enableAutoGen = " + z19, null);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 0);
        it1 it1Var = new it1();
        it1Var.set(0, 1);
        it1Var.set(1, 0);
        it1Var.set(2, Integer.valueOf(z16 ? 1 : 0));
        it1Var.set(3, Integer.valueOf(z17 ? 1 : 0));
        it1Var.set(4, Integer.valueOf(z18 ? 1 : 0));
        it1Var.set(5, 0);
        it1Var.set(6, Integer.valueOf(z19 ? 1 : 0));
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(it1Var.toByteArray()));
        l3Var.s1(ms0Var, pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object v1(com.tencent.mm.plugin.finder.live.plugin.l3 r7, xd2.b r8, kotlin.coroutines.Continuation r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof com.tencent.mm.plugin.finder.live.plugin.h3
            if (r0 == 0) goto L16
            r0 = r9
            com.tencent.mm.plugin.finder.live.plugin.h3 r0 = (com.tencent.mm.plugin.finder.live.plugin.h3) r0
            int r1 = r0.f106809g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f106809g = r1
            goto L1b
        L16:
            com.tencent.mm.plugin.finder.live.plugin.h3 r0 = new com.tencent.mm.plugin.finder.live.plugin.h3
            r0.<init>(r7, r9)
        L1b:
            r6 = r0
            java.lang.Object r9 = r6.f106807e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f106809g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r7 = r6.f106806d
            com.tencent.mm.plugin.finder.live.plugin.l3 r7 = (com.tencent.mm.plugin.finder.live.plugin.l3) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L69
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r9)
            wq4.jp1 r8 = r8.f422629t
            if (r8 == 0) goto L4f
            r9 = 44
            com.tencent.mm.protobuf.f r8 = r8.getCustom(r9)
            wq4.uz1 r8 = (wq4.uz1) r8
            if (r8 == 0) goto L4f
            r9 = 12
            long r8 = r8.getLong(r9)
            goto L51
        L4f:
            r8 = 0
        L51:
            java.lang.Class<pp2.f5> r1 = pp2.f5.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.f5 r1 = (pp2.f5) r1
            r4 = 0
            r5 = 0
            r6.f106806d = r7
            r6.f106809g = r2
            dz0.w6 r1 = (dz0.w6) r1
            r2 = r8
            java.lang.Object r9 = r1.hh(r2, r4, r5, r6)
            if (r9 != r0) goto L69
            goto L6f
        L69:
            com.tencent.mm.protocal.protobuf.FinderObject r9 = (com.tencent.mm.protocal.protobuf.FinderObject) r9
            r7.T = r9
            oh5.f0 r0 = oh5.f0.f319900a
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.l3.v1(com.tencent.mm.plugin.finder.live.plugin.l3, xd2.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void w1(l3 l3Var, int i16) {
        l3Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "updateReplayStatus " + i16, null);
        xd2.b bVar = l3Var.S;
        if (bVar != null) {
            jp1 jp1Var = bVar.f422629t;
            if (jp1Var != null) {
                jp1Var.set(31, Integer.valueOf(i16));
            }
            l3Var.D1(bVar);
        }
    }

    public static final void y1(LinearLayout linearLayout, List list) {
        int i16 = list.size() > 1 ? 24 : 32;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v91 v91Var = (v91) it.next();
            String string = v91Var.getString(1);
            if (string != null) {
                ImageView imageView = new ImageView(linearLayout.getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(is4.a.b(imageView.getContext(), i16), is4.a.b(imageView.getContext(), i16));
                if (linearLayout.getChildCount() != 0) {
                    layoutParams.setMarginStart(is4.a.b(imageView.getContext(), 6));
                }
                imageView.setLayoutParams(layoutParams);
                md2.k4 k4Var = md2.k4.f304092a;
                int integer = v91Var.getInteger(0);
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.l().c(new oe2.w(string, null, 2, null), imageView, (integer == 1 || integer == 2) ? p1Var.h(oe2.o1.f319033o) : p1Var.h(oe2.o1.f319029h));
                linearLayout.addView(imageView);
            }
        }
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        com.tencent.mm.plugin.finder.live.widget.ku kuVar = this.U;
        if (kuVar != null) {
            kuVar.w(i16, i17, intent);
        }
    }

    public final View A1() {
        Object value = ((oh5.n) this.N).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    @Override // aj0.a
    public boolean B0() {
        if (this.f107264p.getLiveRole() != 1) {
            return false;
        }
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Jc(yc2.f1.f433858g, "");
        return false;
    }

    public final String B1(boolean z16) throws Resources.NotFoundException {
        boolean z17 = ((h62.a0) P0(h62.a0.class)).f259235i;
        ViewGroup viewGroup = this.f3734d;
        if (z17) {
            String string = viewGroup.getContext().getResources().getString(R.string.d3q);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (zd2.g0.D3((zd2.g0) P0(zd2.g0.class), null, 1, null)) {
            String string2 = viewGroup.getContext().getResources().getString(R.string.d3p);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        String string3 = z16 ? viewGroup.getContext().getResources().getString(R.string.nh4) : viewGroup.getContext().getResources().getString(R.string.d3o);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }

    public final void C1(xd2.b bVar) {
        nx3 nx3Var;
        a21 a21Var = bVar.f422631v;
        Long lValueOf = (a21Var == null || (nx3Var = (nx3) a21Var.getCustom(21)) == null) ? null : Long.valueOf(nx3Var.getLong(0));
        if (lValueOf == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LiveAnchorAfterPlugin", "prepareNoticePanel: displayFlag is null", null);
            View view = this.B;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin", "prepareNoticePanel", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/AnchorFinishInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin", "prepareNoticePanel", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/AnchorFinishInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        boolean zY = ah0.v.y((int) lValueOf.longValue(), 1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "prepareNoticePanel: canShowNoticePanel=" + zY, null);
        if (!zY) {
            View view2 = this.B;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin", "prepareNoticePanel", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/AnchorFinishInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin", "prepareNoticePanel", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/AnchorFinishInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = this.B;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin", "prepareNoticePanel", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/AnchorFinishInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin", "prepareNoticePanel", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/AnchorFinishInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView noticeCreateBtn = this.C;
        kotlin.jvm.internal.o.f(noticeCreateBtn, "noticeCreateBtn");
        com.tencent.mm.ui.sj.a(noticeCreateBtn);
        ld2.u.n(this, null, null, new l2(this, null), 3, null);
    }

    public final void D1(xd2.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", " liveInfo:" + qd2.a.f335566a.y(((zd2.x0) P0(zd2.x0.class)).f444317q) + ", haveJoinLive:" + ((zd2.v0) P0(zd2.v0.class)).P + " replaySwitchStatus=" + bVar.f422627r, null);
        ld2.u.n(this, null, null, new n2(bVar, this, null), 3, null);
    }

    public final void E1(int i16) throws JSONException {
        k52 k52Var;
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("diagnosis_id", this.Q);
        String str = "";
        jSONObject.put("browse_time", i16 == 3 ? String.valueOf(System.currentTimeMillis() - this.R) : "");
        kotlinx.coroutines.flow.i2 i2Var = ((zd2.z0) P0(zd2.z0.class)).f444366m;
        if (i2Var != null && (k52Var = (k52) ((kotlinx.coroutines.flow.g3) i2Var).getValue()) != null && (string = k52Var.getString(1)) != null) {
            str = string;
        }
        jSONObject.put("anchor_category", str);
        yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
        yc2.f1 f1Var = yc2.f1.f433859h;
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        h0Var.Jc(f1Var, string2);
    }

    public final void F1(String str, ImageView imageView, int i16) {
        if (str == null || str.length() == 0) {
            if (i16 > 0) {
                ah0.v.V(new u2(imageView, this, i16));
            }
        } else {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(str, com.tencent.mm.plugin.finder.storage.f40.f119622f));
            t2 t2Var = new t2(imageView, i16, str, this);
            cVarA.getClass();
            cVarA.f247285d = t2Var;
            cVarA.f();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    public final void G1(final di5.a aVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "[show] livingToFinish=" + this.P, null);
        boolean z16 = this.P;
        ImageView imageView = this.f107268t;
        if (z16 || md2.k4.f304092a.X1(S0())) {
            ViewGroup viewGroup = this.f3734d;
            viewGroup.setAlpha(0.0f);
            K0(0);
            imageView.setVisibility(0);
            viewGroup.animate().alpha(1.0f).setDuration(300L).withEndAction(aVar != null ? new Runnable(aVar) { // from class: com.tencent.mm.plugin.finder.live.plugin.v2

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f108615d;

                {
                    kotlin.jvm.internal.o.g(aVar, "function");
                    this.f108615d = aVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f108615d.invoke();
                }
            } : null).start();
        } else {
            K0(0);
            imageView.setVisibility(0);
            if (aVar != null) {
                aVar.invoke();
            }
        }
        if (this.f107264p.getLiveRole() == 1) {
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).Jc(yc2.f1.f433856e, "");
        }
        L1(null);
    }

    public final void H1(xd2.b bVar) {
        String string;
        com.tencent.mm.feature.finder.live.v4 v4Var = (com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class);
        jp1 jp1Var = bVar.f422629t;
        boolean z16 = true;
        boolean z17 = zd2.g0.D3((zd2.g0) P0(zd2.g0.class), null, 1, null) || !v4Var.Fa(jp1Var != null ? jp1Var.getInteger(37) : 0);
        if (!z17) {
            nf1 nf1Var = bVar.f422630u;
            if ((nf1Var != null ? nf1Var.getInteger(0) : 0) != 0) {
                if ((nf1Var != null ? nf1Var.getInteger(1) : 0) != 0) {
                    z16 = false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "showGenReplayPanel cantShowDanmuEntrance: " + z17 + "\uff0ccantShowHighLightLayout: " + z16, null);
        if (this.U == null) {
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            com.tencent.mm.plugin.finder.live.widget.ku kuVar = new com.tencent.mm.plugin.finder.live.widget.ku(context, S0().f363005i, false, null, 12, null);
            kuVar.f112357m = z17;
            kuVar.f112356i = z16;
            a21 a21Var = bVar.f422631v;
            if (a21Var == null || (string = a21Var.getString(34)) == null) {
                p72 p72Var = bVar.f422632w;
                string = p72Var != null ? p72Var.getString(12) : null;
            }
            if (string == null) {
                string = "";
            }
            kuVar.f112358n = string;
            this.U = kuVar;
            kuVar.f112359o = new b3(this, bVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "replayGenWidget show", null);
        com.tencent.mm.plugin.finder.live.widget.ku kuVar2 = this.U;
        if (kuVar2 != null) {
            kuVar2.x(((zd2.v0) P0(zd2.v0.class)).h4(), B1(false));
        }
    }

    public final void I1(String str) {
        ld2.f.f297606a.b(((zd2.v0) P0(zd2.v0.class)).f444185n, ((zd2.v0) P0(zd2.v0.class)).h4(), this.f107267s, null);
    }

    @Override // aj0.a
    public void J0() throws JSONException {
        if (this.R > 0) {
            E1(3);
            this.R = 0L;
        }
    }

    public final void J1() {
        if (((zd2.v0) P0(zd2.v0.class)).D4()) {
            return;
        }
        this.f107267s.setBackgroundColor(this.f3734d.getContext().getResources().getColor(R.color.on));
        b32.s1 s1VarB = ((zd2.v0) P0(zd2.v0.class)).f444185n != null ? b32.h.f11556a.b(((zd2.v0) P0(zd2.v0.class)).f444185n) : null;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(s1VarB != null ? s1VarB.field_avatarUrl : null)) {
            String str = s1VarB != null ? s1VarB.field_avatarUrl : null;
            if (str == null) {
                str = "";
            }
            I1(str);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "update bg fail,contact is null!", null);
        rg0.j1.n().f345592b.a(3736, this);
        qb2.dd ddVarV0 = V0();
        if (ddVarV0 != null) {
            ((qb2.e4) ddVarV0).w(((zd2.v0) P0(zd2.v0.class)).f444185n);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:520:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0732  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x098f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K1(xd2.b r45) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2896
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.l3.K1(xd2.b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L1(xd2.b r8) {
        /*
            r7 = this;
            b32.g r0 = b32.h.f11556a
            java.lang.String r1 = "Entrance_LiveComplete"
            boolean r0 = r0.d(r1)
            android.widget.TextView r1 = r7.f107266r
            if (r8 == 0) goto L77
            wq4.a21 r8 = r8.f422631v
            if (r8 == 0) goto L77
            r2 = 31
            com.tencent.mm.protobuf.f r8 = r8.getCustom(r2)
            wq4.pa1 r8 = (wq4.pa1) r8
            if (r8 == 0) goto L77
            if (r0 == 0) goto L72
            r0 = 0
            boolean r8 = r8.getBoolean(r0)
            if (r8 == 0) goto L72
            y62.da r8 = y62.ta.f431769x
            tb2.e r2 = r7.S0()
            yc2.r1 r3 = yc2.r1.D2
            r4 = 0
            r8.d(r2, r3, r4)
            java.lang.Class<y62.ta> r8 = y62.ta.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r8 = r7.T0(r8)
            y62.ta r8 = (y62.ta) r8
            if (r8 == 0) goto L45
            com.tencent.mm.plugin.finder.live.plugin.j3 r2 = new com.tencent.mm.plugin.finder.live.plugin.j3
            r2.<init>(r7)
            com.tencent.mm.plugin.finder.live.widget.qy r8 = r8.f431771n
            if (r8 == 0) goto L45
            r8.T(r2)
        L45:
            com.tencent.mm.plugin.report.service.g0 r8 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r2 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3 = 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            long r4 = nt0.kc.c()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            android.view.ViewGroup r5 = r7.f106919f
            android.content.Context r5 = r5.getContext()
            java.lang.String r6 = "getContext(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            java.lang.String r5 = np2.c.e(r5)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r4, r5}
            r3 = 22748(0x58dc, float:3.1877E-41)
            r8.c(r3, r2)
            goto L74
        L72:
            r0 = 8
        L74:
            r1.setVisibility(r0)
        L77:
            com.tencent.mm.plugin.finder.live.plugin.k3 r8 = new com.tencent.mm.plugin.finder.live.plugin.k3
            r8.<init>(r7)
            r1.setOnClickListener(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.l3.L1(xd2.b):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        xd2.b bVar;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 27) {
            this.P = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_LIVE_FINISH_MANUAL") : false;
        } else if (iOrdinal == 112 && ((zd2.v0) P0(zd2.v0.class)).Q4() && (bVar = this.S) != null) {
            C1(bVar);
        }
    }

    public final void M1(boolean z16) throws Resources.NotFoundException {
        y62.ta taVar = (y62.ta) T0(y62.ta.class);
        boolean z17 = false;
        if (taVar != null && taVar.R3(py1.FINDER_LIVE_QUEST_COMM_TARGET_TYPE_CREATE_NOTICE_COUNT)) {
            z17 = true;
        }
        if (!z16 || z17) {
            ViewGroup viewGroup = this.f106919f;
            String string = viewGroup.getContext().getResources().getString(R.string.mpo);
            TextView textView = this.E;
            textView.setText(string);
            textView.setTextColor(viewGroup.getContext().getResources().getColor(R.color.ao));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        rg0.j1.n().f345592b.s(3736, this);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        String headUrl;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "onSceneEnd errType:" + i16 + ", errCode:" + i17 + ", scene:" + n1Var, null);
        if (n1Var instanceof f11.b) {
            g32.r6 r6Var = (g32.r6) ((f11.b) n1Var);
            FinderContact finderContactV = r6Var.V();
            StringBuilder sb6 = new StringBuilder("update bg,user page isOnlyFetchUserInfo:");
            sb6.append(r6Var.f235681i);
            sb6.append(", local username:");
            sb6.append(((zd2.v0) P0(zd2.v0.class)).f444185n);
            sb6.append(",req username:");
            sb6.append(r6Var.f235679g);
            sb6.append("\uff0ccontact username:");
            sb6.append(finderContactV != null ? finderContactV.getUsername() : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", sb6.toString(), null);
            if (r6Var.f235681i && kotlin.jvm.internal.o.b(r6Var.f235679g, ((zd2.v0) P0(zd2.v0.class)).f444185n)) {
                rg0.j1.n().f345592b.s(3736, this);
                if (finderContactV == null || (headUrl = finderContactV.getHeadUrl()) == null) {
                    return;
                }
                I1(headUrl);
            }
        }
    }

    public final void s1(ms0 ms0Var, di5.p pVar) {
        rb2.f1 f1Var = new rb2.f1(((zd2.x0) P0(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) P0(zd2.x0.class)).f444313m, 0, ms0Var);
        Context context = this.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f1Var.q(context, null, 0L);
        ah0.v.S(f1Var.j(), new d1(this, pVar));
    }

    public final void x1(u91 u91Var) throws Resources.NotFoundException {
        TextView textView;
        LinearLayout linearLayout;
        v91 v91Var;
        String string;
        LinkedList list;
        String string2;
        ViewGroup viewGroup = this.f3734d;
        String string3 = viewGroup.getContext().getResources().getString(R.string.ngy);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        int integer = u91Var.getInteger(0);
        View view = null;
        view = null;
        view = null;
        view = null;
        if (integer == 1) {
            x91 x91Var = (x91) u91Var.getCustom(1);
            String string4 = x91Var != null ? x91Var.getString(1) : null;
            if (string4 != null) {
                string3 = string4;
            }
            x91 x91Var2 = (x91) u91Var.getCustom(1);
            h0Var.f292782d = x91Var2 != null ? (FinderJumpInfo) x91Var2.getCustom(2) : null;
        } else if (integer == 2) {
            w91 w91Var = (w91) u91Var.getCustom(2);
            String string5 = w91Var != null ? w91Var.getString(1) : null;
            if (string5 != null) {
                string3 = string5;
            }
            w91 w91Var2 = (w91) u91Var.getCustom(2);
            h0Var.f292782d = w91Var2 != null ? (FinderJumpInfo) w91Var2.getCustom(2) : null;
        }
        this.K.setText(string3);
        this.f107263J.setOnClickListener(new n1(h0Var, this));
        LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(viewGroup.getContext());
        FinderLivePushReplaceLayout finderLivePushReplaceLayout = this.L;
        View viewInflate = layoutInflaterB.inflate(R.layout.e3t, (ViewGroup) finderLivePushReplaceLayout, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tcd);
        if (textView2 != null && (textView = (TextView) viewInflate.findViewById(R.id.tsp)) != null && (linearLayout = (LinearLayout) viewInflate.findViewById(R.id.t8d)) != null) {
            int integer2 = u91Var.getInteger(0);
            if (integer2 == 1) {
                x91 x91Var3 = (x91) u91Var.getCustom(1);
                textView2.setText(x91Var3 != null ? x91Var3.getString(4) : null);
                bv4.m mVarC = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.w5 w5Var = (pp2.w5) mVarC;
                x91 x91Var4 = (x91) u91Var.getCustom(1);
                textView.setText(pp2.w5.u5(w5Var, (x91Var4 == null || (string = x91Var4.getString(0)) == null) ? "" : string, (int) textView.getTextSize(), true, null, 0, null, 56, null));
                x91 x91Var5 = (x91) u91Var.getCustom(1);
                if (x91Var5 != null && (v91Var = (v91) x91Var5.getCustom(3)) != null) {
                    y1(linearLayout, ph5.b0.c(v91Var));
                }
            } else if (integer2 == 2) {
                textView2.setVisibility(8);
                bv4.m mVarC2 = bv4.n0.c(pp2.w5.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.w5 w5Var2 = (pp2.w5) mVarC2;
                w91 w91Var3 = (w91) u91Var.getCustom(2);
                textView.setText(pp2.w5.u5(w5Var2, (w91Var3 == null || (string2 = w91Var3.getString(0)) == null) ? "" : string2, (int) textView.getTextSize(), true, null, 0, null, 56, null));
                w91 w91Var4 = (w91) u91Var.getCustom(2);
                if (w91Var4 != null && (list = w91Var4.getList(3)) != null) {
                    y1(linearLayout, list);
                }
            }
            view = viewInflate;
        }
        if (view != null) {
            if (!(finderLivePushReplaceLayout.getChildCount() == 0)) {
                finderLivePushReplaceLayout.a(view, ld2.z.f297855e, 300L);
                return;
            }
            ld2.z zVar = ld2.z.f297854d;
            int i16 = FinderLivePushReplaceLayout.f109377d;
            finderLivePushReplaceLayout.a(view, zVar, 0L);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        LiveMutableData liveMutableData;
        super.y0();
        y62.za zaVar = (y62.za) T0(y62.za.class);
        if (zaVar == null || (liveMutableData = zaVar.f432317n) == null) {
            return;
        }
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new g2(this));
    }

    public final View z1() {
        Object value = ((oh5.n) this.M).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
