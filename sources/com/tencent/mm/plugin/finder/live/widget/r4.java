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
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.az2;
import wq4.gk1;
import wq4.hk1;
import wq4.ny2;
import wq4.qs3;
import wq4.t96;
import wq4.tx2;
import wq4.xx2;
import wq4.yx2;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class r4 {

    /* renamed from: a */
    public final ViewGroup f112988a;

    /* renamed from: b */
    public final aj0.c f112989b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112990c;

    /* renamed from: d */
    public final String f112991d;

    /* renamed from: e */
    public TextView f112992e;

    /* renamed from: f */
    public TextView f112993f;

    /* renamed from: g */
    public FrameLayout f112994g;

    /* renamed from: h */
    public final WxRecyclerAdapter f112995h;

    /* renamed from: i */
    public final ArrayList f112996i;

    /* renamed from: j */
    public hk1 f112997j;

    /* renamed from: k */
    public FrameLayout f112998k;

    /* renamed from: l */
    public String f112999l;

    /* renamed from: m */
    public boolean f113000m;

    /* renamed from: n */
    public boolean f113001n;

    /* renamed from: o */
    public View f113002o;

    /* renamed from: p */
    public LiveBottomSheetPanel f113003p;

    /* renamed from: q */
    public RecyclerView f113004q;

    /* renamed from: r */
    public pk0.f0 f113005r;

    /* renamed from: s */
    public View f113006s;

    public r4(Context context, ViewGroup root, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112988a = root;
        this.f112989b = statusMonitor;
        this.f112990c = basePlugin;
        this.f112991d = "Finder.FinderLiveAnchorGameWidget";
        ArrayList arrayList = new ArrayList();
        this.f112996i = arrayList;
        this.f113000m = true;
        View viewFindViewById = root.findViewById(R.id.ejr);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113002o = viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.u8);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f113004q = recyclerView;
        recyclerView.setItemViewCacheSize(30);
        View viewFindViewById3 = root.findViewById(R.id.u3);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113003p = (LiveBottomSheetPanel) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.u4);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113006s = viewFindViewById4;
        this.f112992e = (TextView) root.findViewById(R.id.u7);
        this.f112993f = (TextView) root.findViewById(R.id.u5);
        this.f112994g = (FrameLayout) root.findViewById(R.id.u6);
        this.f112998k = (FrameLayout) root.findViewById(R.id.u1);
        LiveBottomSheetPanel liveBottomSheetPanel = this.f113003p;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        liveBottomSheetPanel.setOnVisibilityListener(new h4(this));
        View view = this.f113002o;
        if (view == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        view.post(new i4(this));
        TextView textView = this.f112992e;
        if (textView != null) {
            s65.a1.h(textView, new j4(this));
        }
        View view2 = this.f113002o;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        view2.setOnClickListener(a4.f111216d);
        FrameLayout frameLayout = this.f112998k;
        if (frameLayout != null) {
            frameLayout.setOnClickListener(new b4(this));
        }
        View view3 = this.f113006s;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("emptySpace");
            throw null;
        }
        view3.setOnClickListener(new c4(this));
        TextView textView2 = this.f112992e;
        if (textView2 != null) {
            textView2.setOnClickListener(new d4(this, context));
        }
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.live.widget.FinderLiveAnchorGameTogetherWidget$5
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 1) {
                    return new qd2.n();
                }
                if (type != 0 && type == 2) {
                    if (this.this$0.g()) {
                        gk1 gk1Var = ((zd2.v0) this.this$0.f112990c.S0().a(zd2.v0.class)).f444216s2;
                        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        pp2.qa qaVar = (pp2.qa) mVarC;
                        yc2.i4 i4Var = yc2.i4.f434023u1;
                        lf0.g gVar = new lf0.g();
                        r4 r4Var = this.this$0;
                        gVar.o("result", 5);
                        gVar.h("appid", gk1Var != null ? gk1Var.getString(2) : null);
                        md2.k4 k4Var = md2.k4.f304092a;
                        az2 az2Var = ((zd2.v0) r4Var.f112990c.P0(zd2.v0.class)).V5;
                        gVar.o("game_type", k4Var.i3(az2Var != null ? az2Var.getInteger(2) : 0));
                        gVar.h("team_type", gk1Var != null ? Integer.valueOf(gk1Var.getInteger(1)) : null);
                        pp2.qa.L6(qaVar, i4Var, gVar.toString(), null, 4, null);
                    } else {
                        ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) this.this$0.f112990c.P0(zd2.z0.class)).f444365i).getValue();
                        zw2 zw2Var = ny2Var != null ? (zw2) ny2Var.getCustom(1) : null;
                        com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
                        lf0.g gVar2 = new lf0.g();
                        gVar2.o("result", 5);
                        gVar2.h("appid", zw2Var != null ? zw2Var.getString(0) : null);
                        gVar2.o("game_type", 2 - (zw2Var != null ? zw2Var.getInteger(13) : 0));
                        gVar2.h("team_type", zw2Var != null ? Integer.valueOf(zw2Var.getInteger(12)) : null);
                        x2Var.d(22, gVar2);
                    }
                    return new qd2.q();
                }
                return new qd2.o();
            }
        }, arrayList, false);
        wxRecyclerAdapter.f20416o = new e4(this);
        this.f112995h = wxRecyclerAdapter;
        RecyclerView recyclerView2 = this.f113004q;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("gameTogetherRv");
            throw null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(context));
        RecyclerView recyclerView3 = this.f113004q;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("gameTogetherRv");
            throw null;
        }
        recyclerView3.setAdapter(wxRecyclerAdapter);
        RecyclerView recyclerView4 = this.f113004q;
        if (recyclerView4 != null) {
            recyclerView4.f(new f4(this));
        } else {
            kotlin.jvm.internal.o.o("gameTogetherRv");
            throw null;
        }
    }

    public static final void a(r4 r4Var) {
        yx2 yx2Var;
        LinkedList<xx2> list;
        String str = r4Var.f112991d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "insertGameWidget", null);
        r4Var.i();
        hk1 hk1Var = r4Var.f112997j;
        if (hk1Var == null || (yx2Var = (yx2) hk1Var.getCustom(0)) == null || (list = yx2Var.getList(0)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (xx2 xx2Var : list) {
            pk0.f0 f0Var = r4Var.f113005r;
            if (f0Var == null) {
                kotlin.jvm.internal.o.o("gameDynamicCardFrameSetRoot");
                throw null;
            }
            arrayList.add(new qd2.p(1, xx2Var, f0Var, null, null, null, 56, null));
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "insertGameWidget is null: false, size: " + arrayList.size() + ' ', null);
        boolean zIsEmpty = arrayList.isEmpty() ^ true;
        WxRecyclerAdapter wxRecyclerAdapter = r4Var.f112995h;
        ArrayList arrayList2 = r4Var.f112996i;
        if (zIsEmpty) {
            int size = arrayList2.size();
            arrayList2.addAll(arrayList);
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemRangeInserted(size, arrayList.size());
            }
        }
        if (r4Var.f113000m) {
            return;
        }
        hk1 hk1Var2 = r4Var.f112997j;
        arrayList2.add(new qd2.p(0, null, null, null, null, hk1Var2 != null ? hk1Var2.getString(3) : null, 30, null));
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemInserted(arrayList2.size());
        }
    }

    public static final void b(r4 r4Var) {
        gk1 gk1Var;
        ArrayList arrayList;
        TextView textView;
        yx2 yx2Var;
        LinkedList<xx2> list;
        String str = r4Var.f112991d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "refreshWidget", null);
        ArrayList arrayList2 = r4Var.f112996i;
        int size = arrayList2.size();
        arrayList2.clear();
        WxRecyclerAdapter wxRecyclerAdapter = r4Var.f112995h;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemRangeRemoved(0, size);
        }
        if (r4Var.g()) {
            gk1Var = ((zd2.v0) r4Var.f112990c.S0().a(zd2.v0.class)).f444216s2;
        } else {
            hk1 hk1Var = r4Var.f112997j;
            gk1Var = hk1Var != null ? (gk1) hk1Var.getCustom(2) : null;
        }
        hk1 hk1Var2 = r4Var.f112997j;
        if (hk1Var2 == null || (yx2Var = (yx2) hk1Var2.getCustom(0)) == null || (list = yx2Var.getList(0)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (xx2 xx2Var : list) {
                pk0.f0 f0Var = r4Var.f113005r;
                if (f0Var == null) {
                    kotlin.jvm.internal.o.o("gameDynamicCardFrameSetRoot");
                    throw null;
                }
                arrayList.add(new qd2.p(1, xx2Var, f0Var, null, null, null, 56, null));
            }
        }
        r4Var.i();
        StringBuilder sb6 = new StringBuilder("isLiving: ");
        sb6.append(r4Var.g());
        sb6.append(", playTogetherInfo: ");
        sb6.append(r4Var.f112997j != null);
        sb6.append(", gameInfo: ");
        sb6.append(arrayList != null);
        sb6.append(", size: ");
        sb6.append(arrayList != null ? arrayList.size() : 0);
        sb6.append(" teamInfo is null : ");
        sb6.append(gk1Var == null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if ((arrayList != null ? arrayList.size() : 0) > 0 || r4Var.c()) {
            r4Var.d();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            if (!r4Var.f113000m) {
                hk1 hk1Var3 = r4Var.f112997j;
                arrayList2.add(new qd2.p(0, null, null, null, null, hk1Var3 != null ? hk1Var3.getString(3) : null, 30, null));
            }
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            if ((arrayList != null ? arrayList.size() : 0) == 0) {
                r4Var.l();
                return;
            }
            return;
        }
        StringBuilder sb7 = new StringBuilder("wording: ");
        hk1 hk1Var4 = r4Var.f112997j;
        sb7.append(hk1Var4 != null ? hk1Var4.getString(3) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        hk1 hk1Var5 = r4Var.f112997j;
        String string = hk1Var5 != null ? hk1Var5.getString(3) : null;
        if (((string == null || string.length() == 0) ? 1 : 0) == 0 && (textView = r4Var.f112993f) != null) {
            hk1 hk1Var6 = r4Var.f112997j;
            textView.setText(hk1Var6 != null ? hk1Var6.getString(3) : null);
        }
        r4Var.k();
    }

    public static void h(r4 r4Var, boolean z16, boolean z17, int i16, Object obj) {
        zw2 zw2Var;
        boolean z18 = (i16 & 1) != 0 ? false : z16;
        boolean z19 = (i16 & 2) != 0 ? false : z17;
        r4Var.getClass();
        String string = null;
        if (!z19) {
            r4Var.f112999l = null;
            r4Var.f113000m = true;
            r4Var.f113001n = false;
        }
        if (!z18 && !z19) {
            LiveBottomSheetPanel liveBottomSheetPanel = r4Var.f113003p;
            if (liveBottomSheetPanel == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            if (!liveBottomSheetPanel.isShowing) {
                liveBottomSheetPanel.f();
            }
            TextView textView = r4Var.f112993f;
            if (textView != null) {
                textView.setVisibility(8);
            }
            FrameLayout frameLayout = r4Var.f112994g;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            TextView textView2 = r4Var.f112992e;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        r4Var.f113001n = true;
        boolean zG = r4Var.g();
        ViewGroup viewGroup = r4Var.f112988a;
        com.tencent.mm.plugin.finder.live.plugin.i iVar = r4Var.f112990c;
        if (zG) {
            ma5.g gVarJ = new i62.r(((zd2.x0) iVar.P0(zd2.x0.class)).f444313m, ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0), com.tencent.mm.protobuf.g.b(((zd2.x0) iVar.P0(zd2.x0.class)).f444314n), ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u, 1, r4Var.f112999l, z19).j();
            gVarJ.K(new l4(r4Var, z19, z18));
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ.m((MMActivity) context);
        } else {
            ny2 ny2Var = (ny2) ((kotlinx.coroutines.flow.g3) ((zd2.z0) iVar.P0(zd2.z0.class)).f444365i).getValue();
            if (ny2Var != null && (zw2Var = (zw2) ny2Var.getCustom(1)) != null) {
                string = zw2Var.getString(0);
            }
            if (string == null) {
                string = "";
            }
            ma5.g gVarJ2 = new i62.v(string, 0, true, r4Var.f112999l, z19, null, 32, null).j();
            gVarJ2.K(new k4(r4Var, z19, z18));
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            gVarJ2.m((MMActivity) context2);
        }
        if (!r4Var.g()) {
            com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
            lf0.g gVar = new lf0.g();
            gVar.o("result", 1);
            x2Var.d(22, gVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.i4 i4Var = yc2.i4.f434023u1;
        lf0.g gVar2 = new lf0.g();
        gVar2.o("result", 1);
        pp2.qa.L6(qaVar, i4Var, gVar2.toString(), null, 4, null);
    }

    public final boolean c() {
        gk1 gk1Var;
        LinkedList list;
        tx2 tx2Var;
        LinkedList list2;
        if (g()) {
            gk1Var = ((zd2.v0) this.f112990c.S0().a(zd2.v0.class)).f444216s2;
        } else {
            hk1 hk1Var = this.f112997j;
            gk1Var = hk1Var != null ? (gk1) hk1Var.getCustom(2) : null;
        }
        StringBuilder sb6 = new StringBuilder("canShowTeamWidget, isLiving: ");
        sb6.append(g());
        sb6.append(", notNull: ");
        sb6.append((gk1Var != null ? (tx2) gk1Var.getCustom(0) : null) != null);
        sb6.append(", size: ");
        sb6.append((gk1Var == null || (tx2Var = (tx2) gk1Var.getCustom(0)) == null || (list2 = tx2Var.getList(0)) == null) ? 0 : list2.size());
        sb6.append(", setting: ");
        sb6.append(gk1Var != null ? Integer.valueOf(gk1Var.getInteger(1)) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f112991d, sb6.toString(), null);
        if ((gk1Var != null ? (tx2) gk1Var.getCustom(0) : null) == null) {
            return false;
        }
        tx2 tx2Var2 = (tx2) gk1Var.getCustom(0);
        return ((tx2Var2 == null || (list = tx2Var2.getList(0)) == null) ? 0 : list.size()) > 0 && gk1Var.getInteger(1) != 0;
    }

    public final void d() {
        gk1 gk1Var;
        if (g()) {
            gk1Var = ((zd2.v0) this.f112990c.S0().a(zd2.v0.class)).f444216s2;
        } else {
            hk1 hk1Var = this.f112997j;
            gk1Var = hk1Var != null ? (gk1) hk1Var.getCustom(2) : null;
        }
        gk1 gk1Var2 = gk1Var;
        if (c()) {
            this.f112996i.add(0, new qd2.p(2, null, null, gk1Var2, null, null, 54, null));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0044, code lost:
    
        if ((r1 == null || r1.length() == 0) == false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e() {
        /*
            r4 = this;
            wq4.hk1 r0 = r4.f112997j
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Ld
            com.tencent.mm.protobuf.f r0 = r0.getCustom(r2)
            wq4.t96 r0 = (wq4.t96) r0
            goto Le
        Ld:
            r0 = r1
        Le:
            if (r0 == 0) goto L6c
            wq4.hk1 r0 = r4.f112997j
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
            wq4.hk1 r0 = r4.f112997j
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
            if (r0 != 0) goto L6c
        L46:
            android.widget.TextView r0 = r4.f112992e
            if (r0 != 0) goto L4b
            goto L4e
        L4b:
            r0.setVisibility(r3)
        L4e:
            android.widget.TextView r0 = r4.f112992e
            if (r0 != 0) goto L53
            goto L76
        L53:
            wq4.hk1 r1 = r4.f112997j
            if (r1 == 0) goto L66
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r2)
            wq4.t96 r1 = (wq4.t96) r1
            if (r1 == 0) goto L66
            java.lang.String r1 = r1.getString(r2)
            if (r1 == 0) goto L66
            goto L68
        L66:
            java.lang.String r1 = ""
        L68:
            r0.setText(r1)
            goto L76
        L6c:
            android.widget.TextView r0 = r4.f112992e
            if (r0 != 0) goto L71
            goto L76
        L71:
            r1 = 8
            r0.setVisibility(r1)
        L76:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.r4.e():void");
    }

    public final int f(int i16, List list) {
        Iterator it = list.iterator();
        int i17 = 0;
        while (it.hasNext()) {
            if (((qs3) it.next()).getInteger(1) == i16) {
                return i17;
            }
            i17++;
        }
        return -1;
    }

    public final boolean g() {
        return qb2.nc.f334681a.x();
    }

    public final void i() {
        yx2 yx2Var;
        LinkedList list;
        yx2 yx2Var2;
        LinkedList list2;
        t96 t96Var;
        gk1 gk1Var;
        tx2 tx2Var;
        LinkedList list3;
        gk1 gk1Var2;
        StringBuilder sb6 = new StringBuilder("teamInfo: isnull: ");
        hk1 hk1Var = this.f112997j;
        int i16 = 0;
        sb6.append((hk1Var != null ? (gk1) hk1Var.getCustom(2) : null) == null);
        sb6.append(", lastJoin: ");
        hk1 hk1Var2 = this.f112997j;
        sb6.append((hk1Var2 == null || (gk1Var2 = (gk1) hk1Var2.getCustom(2)) == null) ? null : Integer.valueOf(gk1Var2.getInteger(1)));
        sb6.append(", size: ");
        hk1 hk1Var3 = this.f112997j;
        sb6.append((hk1Var3 == null || (gk1Var = (gk1) hk1Var3.getCustom(2)) == null || (tx2Var = (tx2) gk1Var.getCustom(0)) == null || (list3 = tx2Var.getList(0)) == null) ? null : Integer.valueOf(list3.size()));
        String string = sb6.toString();
        String str = this.f112991d;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        StringBuilder sb7 = new StringBuilder("cornerInfo: wording");
        hk1 hk1Var4 = this.f112997j;
        sb7.append((hk1Var4 == null || (t96Var = (t96) hk1Var4.getCustom(1)) == null) ? null : t96Var.getString(1));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        StringBuilder sb8 = new StringBuilder("bottomWording: ");
        hk1 hk1Var5 = this.f112997j;
        sb8.append(hk1Var5 != null ? hk1Var5.getString(3) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
        StringBuilder sb9 = new StringBuilder("playTogetherList: ");
        hk1 hk1Var6 = this.f112997j;
        sb9.append((hk1Var6 != null ? (yx2) hk1Var6.getCustom(0) : null) == null);
        sb9.append(", itemList size: ");
        hk1 hk1Var7 = this.f112997j;
        sb9.append((hk1Var7 == null || (yx2Var2 = (yx2) hk1Var7.getCustom(0)) == null || (list2 = yx2Var2.getList(0)) == null) ? null : Integer.valueOf(list2.size()));
        com.tencent.mm.sdk.platformtools.m2.j(str, sb9.toString(), null);
        hk1 hk1Var8 = this.f112997j;
        if (hk1Var8 == null || (yx2Var = (yx2) hk1Var8.getCustom(0)) == null || (list = yx2Var.getList(0)) == null) {
            return;
        }
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "index: " + i16 + ", item: " + ((xx2) obj).getString(2), null);
            i16 = i17;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j() {
        gk1 gk1Var;
        ArrayList arrayList;
        TextView textView;
        yx2 yx2Var;
        LinkedList<xx2> list;
        String str = this.f112991d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "resumeWidget", null);
        if (g()) {
            gk1Var = ((zd2.v0) this.f112990c.S0().a(zd2.v0.class)).f444216s2;
        } else {
            hk1 hk1Var = this.f112997j;
            gk1Var = hk1Var != null ? (gk1) hk1Var.getCustom(2) : null;
        }
        hk1 hk1Var2 = this.f112997j;
        if (hk1Var2 == null || (yx2Var = (yx2) hk1Var2.getCustom(0)) == null || (list = yx2Var.getList(0)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (xx2 xx2Var : list) {
                pk0.f0 f0Var = this.f113005r;
                if (f0Var == null) {
                    kotlin.jvm.internal.o.o("gameDynamicCardFrameSetRoot");
                    throw null;
                }
                arrayList.add(new qd2.p(1, xx2Var, f0Var, null, null, null, 56, null));
            }
        }
        i();
        StringBuilder sb6 = new StringBuilder("isLiving: ");
        sb6.append(g());
        sb6.append(", playTogetherInfo: ");
        sb6.append(this.f112997j != null);
        sb6.append(", gameInfo: ");
        sb6.append(arrayList != null);
        sb6.append(", size: ");
        sb6.append(arrayList != null ? arrayList.size() : 0);
        sb6.append(" teamInfo is null : ");
        sb6.append(gk1Var == null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        int size = arrayList != null ? arrayList.size() : 0;
        WxRecyclerAdapter wxRecyclerAdapter = this.f112995h;
        ArrayList arrayList2 = this.f112996i;
        if (size <= 0 && !c()) {
            StringBuilder sb7 = new StringBuilder("wording: ");
            hk1 hk1Var3 = this.f112997j;
            sb7.append(hk1Var3 != null ? hk1Var3.getString(3) : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
            hk1 hk1Var4 = this.f112997j;
            String string = hk1Var4 != null ? hk1Var4.getString(3) : null;
            if (((string == null || string.length() == 0) ? 1 : 0) == 0 && (textView = this.f112993f) != null) {
                hk1 hk1Var5 = this.f112997j;
                textView.setText(hk1Var5 != null ? hk1Var5.getString(3) : null);
            }
            arrayList2.clear();
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            k();
            return;
        }
        boolean zC = c();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if ((((qd2.p) obj).f335611d == 1) != false) {
                arrayList3.add(obj);
            }
        }
        int size2 = arrayList3.size();
        if ((arrayList != null ? arrayList.size() : 0) != size2) {
            arrayList2.clear();
            d();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            if (!this.f113000m) {
                hk1 hk1Var6 = this.f112997j;
                arrayList2.add(new qd2.p(0, null, null, null, null, hk1Var6 != null ? hk1Var6.getString(3) : null, 30, null));
            }
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        } else {
            Iterator it = arrayList2.iterator();
            int i16 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i16 = -1;
                    break;
                } else if ((((qd2.p) it.next()).f335611d == 1) == true) {
                    break;
                } else {
                    i16++;
                }
            }
            if (arrayList != null) {
                for (Object obj2 : arrayList) {
                    int i17 = i + 1;
                    if (i < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    qd2.p pVar = (qd2.p) obj2;
                    while (((qd2.p) arrayList2.get(i16)).f335611d != 1 && i16 < arrayList2.size() - 1) {
                        i16++;
                    }
                    arrayList2.set(i16, pVar);
                    i16++;
                    i = i17;
                }
            }
            if (size2 > 0 && wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyItemRangeChanged(zC ? 1 : 0, size2, "checkDataChange");
            }
        }
        l();
    }

    public final void k() {
        LiveBottomSheetPanel liveBottomSheetPanel = this.f113003p;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        if (!liveBottomSheetPanel.isShowing) {
            if (liveBottomSheetPanel == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            liveBottomSheetPanel.f();
        }
        TextView textView = this.f112993f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        FrameLayout frameLayout = this.f112994g;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        e();
    }

    public final void l() {
        LiveBottomSheetPanel liveBottomSheetPanel = this.f113003p;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        if (!liveBottomSheetPanel.isShowing) {
            if (liveBottomSheetPanel == null) {
                kotlin.jvm.internal.o.o("container");
                throw null;
            }
            liveBottomSheetPanel.f();
        }
        TextView textView = this.f112993f;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout = this.f112994g;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        e();
    }
}
