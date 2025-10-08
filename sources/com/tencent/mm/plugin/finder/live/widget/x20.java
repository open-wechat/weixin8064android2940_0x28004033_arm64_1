package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import wq4.az2;
import wq4.hk1;
import wq4.ok1;
import wq4.uy0;

/* loaded from: classes3.dex */
public final class x20 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f113592a;

    /* renamed from: b, reason: collision with root package name */
    public final aj0.c f113593b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f113594c;

    /* renamed from: d, reason: collision with root package name */
    public final String f113595d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f113596e;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f113597f;

    /* renamed from: g, reason: collision with root package name */
    public View f113598g;

    /* renamed from: h, reason: collision with root package name */
    public LiveBottomSheetPanel f113599h;

    /* renamed from: i, reason: collision with root package name */
    public View f113600i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f113601j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f113602k;

    /* renamed from: l, reason: collision with root package name */
    public FrameLayout f113603l;

    /* renamed from: m, reason: collision with root package name */
    public String f113604m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f113605n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f113606o;

    /* renamed from: p, reason: collision with root package name */
    public final WxRecyclerAdapter f113607p;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f113608q;

    /* renamed from: r, reason: collision with root package name */
    public hk1 f113609r;

    /* renamed from: s, reason: collision with root package name */
    public ok1 f113610s;

    /* renamed from: t, reason: collision with root package name */
    public pk0.f0 f113611t;

    public x20(Context context, ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113592a = root;
        this.f113593b = statusMonitor;
        this.f113594c = basePlugin;
        this.f113595d = "Finder.FinderLiveVisitorGameWidget";
        this.f113605n = true;
        ArrayList arrayList = new ArrayList();
        this.f113608q = arrayList;
        View viewFindViewById = root.findViewById(R.id.fpd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113598g = viewFindViewById;
        this.f113596e = (FrameLayout) root.findViewById(R.id.f43732p45);
        View viewFindViewById2 = root.findViewById(R.id.p47);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f113597f = recyclerView;
        recyclerView.setItemViewCacheSize(30);
        this.f113602k = (TextView) root.findViewById(R.id.f43731p44);
        this.f113601j = (TextView) root.findViewById(R.id.p46);
        this.f113603l = (FrameLayout) root.findViewById(R.id.p3z);
        View viewFindViewById3 = root.findViewById(R.id.f43728p41);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113599h = (LiveBottomSheetPanel) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.f43730p43);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113600i = viewFindViewById4;
        LiveBottomSheetPanel liveBottomSheetPanel = this.f113599h;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        liveBottomSheetPanel.setOnVisibilityListener(new s20(this));
        View view = this.f113598g;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        view.post(new t20(this));
        View view2 = this.f113598g;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        view2.setOnClickListener(l20.f112399d);
        FrameLayout frameLayout = this.f113603l;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new m20(this));
        }
        View view3 = this.f113600i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("emptySpace");
            throw null;
        }
        view3.setOnClickListener(new n20(this));
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.widget.FinderLiveVisitorGameTogetherWidget$4
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                uy0 uy0Var;
                if (type == 1) {
                    return new qd2.n();
                }
                if (type != 2) {
                    if (type == 0) {
                        return new qd2.o();
                    }
                    x20 x20Var = this.this$0;
                    return new qd2.s(x20Var.f113594c, x20Var.f113593b);
                }
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0 p0Var = (yc2.p0) mVarC;
                yc2.q3 q3Var = yc2.q3.E;
                lf0.g gVar = new lf0.g();
                gVar.o("type", 32);
                String string = gVar.toString();
                lf0.g gVar2 = new lf0.g();
                x20 x20Var2 = this.this$0;
                gVar2.h("click_id", UUID.randomUUID().toString());
                md2.k4 k4Var = md2.k4.f304092a;
                az2 az2Var = ((zd2.v0) x20Var2.f113594c.P0(zd2.v0.class)).V5;
                gVar2.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0));
                ok1 ok1Var = x20Var2.f113610s;
                gVar2.h("appid", (ok1Var == null || (uy0Var = (uy0) ok1Var.getCustom(21)) == null) ? null : uy0Var.getString(0));
                yc2.p0.Ma(p0Var, q3Var, string, 0L, null, null, gVar2.toString(), null, null, 220, null);
                x20 x20Var3 = this.this$0;
                return new qd2.s(x20Var3.f113594c, x20Var3.f113593b);
            }
        }, arrayList, false);
        wxRecyclerAdapter.f20416o = new o20(this);
        this.f113607p = wxRecyclerAdapter;
        RecyclerView recyclerView2 = this.f113597f;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("gameTogetherRv");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(context));
        RecyclerView recyclerView3 = this.f113597f;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("gameTogetherRv");
            throw null;
        }
        recyclerView3.setAdapter(wxRecyclerAdapter);
        RecyclerView recyclerView4 = this.f113597f;
        if (recyclerView4 != null) {
            recyclerView4.f(new p20(this));
        } else {
            kotlin.jvm.internal.o.o("gameTogetherRv");
            throw null;
        }
    }

    public final boolean a() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f113594c;
        int i16 = ((zd2.v0) iVar.P0(zd2.v0.class)).f444247x2;
        StringBuilder sb6 = new StringBuilder("canShowTeamWidget, teamInfo: ");
        sb6.append(this.f113610s != null);
        sb6.append(", upMode: ");
        sb6.append(i16);
        sb6.append(", isAssist: ");
        sb6.append(((zd2.v0) iVar.P0(zd2.v0.class)).Q);
        com.tencent.mm.sdk.platformtools.m2.j(this.f113595d, sb6.toString(), null);
        return (this.f113610s == null || i16 == 0 || i16 == 1 || ((zd2.v0) iVar.P0(zd2.v0.class)).Q) ? false : true;
    }

    public final void b(boolean z16, di5.a aVar) {
        this.f113606o = true;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = this.f113594c;
        ma5.g gVarJ = new i62.r(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 0, this.f113604m, z16, 16, null).j();
        gVarJ.K(new q20(this, aVar));
        ViewGroup viewGroup = this.f113592a;
        if (viewGroup.getContext() instanceof MMActivity) {
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r18 = this;
            r0 = r18
            com.tencent.mm.plugin.finder.live.plugin.i r1 = r0.f113594c
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            androidx.lifecycle.c1 r3 = r1.P0(r2)
            zd2.v0 r3 = (zd2.v0) r3
            int r3 = r3.f444247x2
            wq4.ok1 r4 = r0.f113610s
            r5 = 0
            if (r4 == 0) goto L19
            if (r3 == 0) goto L19
            r4 = 1
            if (r3 == r4) goto L19
            goto L1a
        L19:
            r4 = r5
        L1a:
            if (r4 == 0) goto Lb2
            androidx.lifecycle.c1 r3 = r1.P0(r2)
            zd2.v0 r3 = (zd2.v0) r3
            boolean r3 = r3.Q
            if (r3 != 0) goto Lb2
            java.util.ArrayList r3 = r0.f113608q
            qd2.p r4 = new qd2.p
            r7 = 2
            r8 = 0
            r9 = 0
            r10 = 0
            wq4.ok1 r11 = r0.f113610s
            r12 = 0
            r13 = 46
            r14 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
            r3.add(r5, r4)
            java.lang.Class<yc2.p0> r3 = yc2.p0.class
            bv4.m r3 = bv4.n0.c(r3)
            java.lang.String r4 = "getService(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            r6 = r3
            yc2.p0 r6 = (yc2.p0) r6
            yc2.q3 r7 = yc2.q3.E
            lf0.g r3 = new lf0.g
            r3.<init>()
            java.lang.String r4 = "type"
            r8 = 32
            r3.o(r4, r8)
            java.lang.String r8 = r3.toString()
            r9 = 0
            r11 = 0
            lf0.g r3 = new lf0.g
            r3.<init>()
            java.util.UUID r4 = java.util.UUID.randomUUID()
            java.lang.String r4 = r4.toString()
            java.lang.String r13 = "click_id"
            r3.h(r13, r4)
            md2.k4 r4 = md2.k4.f304092a
            androidx.lifecycle.c1 r1 = r1.P0(r2)
            zd2.v0 r1 = (zd2.v0) r1
            wq4.az2 r1 = r1.V5
            if (r1 == 0) goto L82
            r2 = 2
            int r1 = r1.getInteger(r2)
            goto L83
        L82:
            r1 = r5
        L83:
            int r1 = r4.i3(r1)
            java.lang.String r2 = "game_type"
            r3.o(r2, r1)
            wq4.ok1 r1 = r0.f113610s
            if (r1 == 0) goto L9f
            r2 = 21
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r2)
            wq4.uy0 r1 = (wq4.uy0) r1
            if (r1 == 0) goto L9f
            java.lang.String r1 = r1.getString(r5)
            goto La0
        L9f:
            r1 = 0
        La0:
            java.lang.String r2 = "appid"
            r3.h(r2, r1)
            java.lang.String r13 = r3.toString()
            r14 = 0
            r15 = 0
            r16 = 220(0xdc, float:3.08E-43)
            r17 = 0
            yc2.p0.Ma(r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.x20.c():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            r4 = this;
            wq4.hk1 r0 = r4.f113609r
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Ld
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.t96 r0 = (wq4.t96) r0
            goto Le
        Ld:
            r0 = r1
        Le:
            if (r0 == 0) goto L7a
            wq4.hk1 r0 = r4.f113609r
            if (r0 == 0) goto L24
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.t96 r0 = (wq4.t96) r0
            if (r0 == 0) goto L24
            r3 = 2
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r3)
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r0 = (com.tencent.mm.protocal.protobuf.FinderJumpInfo) r0
            goto L25
        L24:
            r0 = r1
        L25:
            r3 = 0
            if (r0 != 0) goto L46
            wq4.hk1 r0 = r4.f113609r
            if (r0 == 0) goto L38
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.t96 r0 = (wq4.t96) r0
            if (r0 == 0) goto L38
            java.lang.String r1 = r0.getString(r3)
        L38:
            if (r1 == 0) goto L43
            int r0 = r1.length()
            if (r0 != 0) goto L41
            goto L43
        L41:
            r0 = r3
            goto L44
        L43:
            r0 = r2
        L44:
            if (r0 != 0) goto L7a
        L46:
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r4.f113594c
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r0.P0(r1)
            zd2.v0 r0 = (zd2.v0) r0
            boolean r0 = r0.Q
            if (r0 == 0) goto L7a
            android.widget.TextView r0 = r4.f113601j
            if (r0 != 0) goto L59
            goto L5c
        L59:
            r0.setVisibility(r3)
        L5c:
            android.widget.TextView r0 = r4.f113601j
            if (r0 != 0) goto L61
            goto L84
        L61:
            wq4.hk1 r1 = r4.f113609r
            if (r1 == 0) goto L74
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r2)
            wq4.t96 r1 = (wq4.t96) r1
            if (r1 == 0) goto L74
            java.lang.String r1 = r1.getString(r2)
            if (r1 == 0) goto L74
            goto L76
        L74:
            java.lang.String r1 = ""
        L76:
            r0.setText(r1)
            goto L84
        L7a:
            android.widget.TextView r0 = r4.f113601j
            if (r0 != 0) goto L7f
            goto L84
        L7f:
            r1 = 8
            r0.setVisibility(r1)
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.x20.d():void");
    }

    public final void e() {
        TextView textView;
        LiveBottomSheetPanel liveBottomSheetPanel = this.f113599h;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        if (!liveBottomSheetPanel.isShowing) {
            View view = this.f113598g;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget", "showEmptyTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget", "showEmptyTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LiveBottomSheetPanel liveBottomSheetPanel2 = this.f113599h;
            if (liveBottomSheetPanel2 == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            liveBottomSheetPanel2.f();
        }
        hk1 hk1Var = this.f113609r;
        String string = hk1Var != null ? hk1Var.getString(3) : null;
        if (!(string == null || string.length() == 0) && (textView = this.f113602k) != null) {
            hk1 hk1Var2 = this.f113609r;
            textView.setText(hk1Var2 != null ? hk1Var2.getString(3) : null);
        }
        d();
        TextView textView2 = this.f113602k;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        FrameLayout frameLayout = this.f113596e;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final void f() {
        LiveBottomSheetPanel liveBottomSheetPanel = this.f113599h;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        if (!liveBottomSheetPanel.isShowing) {
            View view = this.f113598g;
            if (view == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget", "showRv", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget", "showRv", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            LiveBottomSheetPanel liveBottomSheetPanel2 = this.f113599h;
            if (liveBottomSheetPanel2 == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            liveBottomSheetPanel2.f();
        }
        d();
        TextView textView = this.f113602k;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout = this.f113596e;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    public final void g(boolean z16) {
        uy0 uy0Var;
        String string = null;
        if (!z16) {
            LiveBottomSheetPanel liveBottomSheetPanel = this.f113599h;
            if (liveBottomSheetPanel == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            if (!liveBottomSheetPanel.isShowing) {
                View view = this.f113598g;
                if (view == null) {
                    kotlin.jvm.internal.o.o("rootView");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTogetherWidget", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                LiveBottomSheetPanel liveBottomSheetPanel2 = this.f113599h;
                if (liveBottomSheetPanel2 == null) {
                    kotlin.jvm.internal.o.o("container");
                    throw null;
                }
                liveBottomSheetPanel2.f();
            }
            TextView textView = this.f113602k;
            if (textView != null) {
                textView.setVisibility(8);
            }
            FrameLayout frameLayout = this.f113596e;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        }
        this.f113604m = null;
        this.f113605n = true;
        this.f113606o = false;
        b(false, new v20(this, z16));
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.E;
        lf0.g gVar = new lf0.g();
        gVar.o("type", 31);
        String string2 = gVar.toString();
        lf0.g gVar2 = new lf0.g();
        gVar2.h("click_id", UUID.randomUUID().toString());
        md2.k4 k4Var = md2.k4.f304092a;
        az2 az2Var = ((zd2.v0) this.f113594c.P0(zd2.v0.class)).V5;
        gVar2.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0));
        ok1 ok1Var = this.f113610s;
        if (ok1Var != null && (uy0Var = (uy0) ok1Var.getCustom(21)) != null) {
            string = uy0Var.getString(0);
        }
        gVar2.h("appid", string);
        yc2.p0.Ma(p0Var, q3Var, string2, 0L, null, null, gVar2.toString(), null, null, 220, null);
    }
}
