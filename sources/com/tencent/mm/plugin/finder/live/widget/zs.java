package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.u05;
import wq4.ur1;

/* loaded from: classes.dex */
public final class zs extends d0 {
    public final LiveRoomControllerStore H;
    public final com.tencent.mm.plugin.finder.live.view.k0 I;

    /* renamed from: J */
    public final String f113832J;
    public LinkedList K;
    public View L;
    public WxRecyclerView M;
    public final oh5.g N;
    public final int[] P;
    public View Q;
    public View R;
    public com.tencent.mm.ui.widget.dialog.i1 S;
    public final int T;
    public final oh5.g U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zs(Context context, LiveRoomControllerStore store, com.tencent.mm.plugin.finder.live.view.k0 pluginLayout) {
        super(context, false, null, 0.75f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(store, "store");
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.H = store;
        this.I = pluginLayout;
        this.f113832J = "FinderLivePrizePanel";
        this.N = oh5.h.a(new as(context));
        this.P = new int[2];
        this.T = 1;
        this.U = oh5.h.a(new rs(this, context));
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object Q(com.tencent.mm.plugin.finder.live.widget.zs r18, wq4.u05 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zs.Q(com.tencent.mm.plugin.finder.live.widget.zs, wq4.u05, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object R(com.tencent.mm.plugin.finder.live.widget.zs r17, int r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zs.R(com.tencent.mm.plugin.finder.live.widget.zs, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final o55.r S(zs zsVar) {
        return (o55.r) ((oh5.n) zsVar.N).getValue();
    }

    public static final void T(zs zsVar) throws JSONException {
        if (zsVar.Z() || zsVar.Y()) {
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(zsVar.f111497e);
            b4Var.f198353c = zsVar.W();
            b4Var.c();
            return;
        }
        d0.h(zsVar, false, 1, null);
        com.tencent.mm.plugin.finder.live.plugin.v10 v10Var = (com.tencent.mm.plugin.finder.live.plugin.v10) zsVar.I.getPlugin(com.tencent.mm.plugin.finder.live.plugin.v10.class);
        if (v10Var != null) {
            v10Var.t1(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object U(com.tencent.mm.plugin.finder.live.widget.zs r10, wq4.ur1 r11, wq4.ur1 r12, kotlin.coroutines.Continuation r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zs.U(com.tencent.mm.plugin.finder.live.widget.zs, wq4.ur1, wq4.ur1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        Context context = this.f111497e;
        M(context.getDrawable(R.drawable.a0l));
        View viewFindViewById = rootView.findViewById(R.id.tp5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = rootView.findViewById(R.id.toz);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.L = viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.tp0);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.M = (WxRecyclerView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.tp1);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.Q = viewFindViewById4;
        View viewFindViewById5 = rootView.findViewById(R.id.tp2);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.R = viewFindViewById5;
        viewFindViewById5.setOnClickListener(new wr(this));
        View view = this.L;
        if (view == null) {
            kotlin.jvm.internal.o.o("panelTitleAdd");
            throw null;
        }
        view.setOnClickListener(new xr(this));
        WxRecyclerView wxRecyclerView = this.M;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("panelContentRv");
            throw null;
        }
        wxRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        WxRecyclerView wxRecyclerView2 = this.M;
        if (wxRecyclerView2 == null) {
            kotlin.jvm.internal.o.o("panelContentRv");
            throw null;
        }
        wxRecyclerView2.setAdapter((qs) ((oh5.n) this.U).getValue());
        yr yrVar = new yr(this);
        WxRecyclerView wxRecyclerView3 = this.M;
        if (wxRecyclerView3 == null) {
            kotlin.jvm.internal.o.o("panelContentRv");
            throw null;
        }
        wxRecyclerView3.T0(yrVar);
        WxRecyclerView wxRecyclerView4 = this.M;
        if (wxRecyclerView4 != null) {
            wxRecyclerView4.P(yrVar);
        } else {
            kotlin.jvm.internal.o.o("panelContentRv");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V() {
        /*
            Method dump skipped, instructions count: 828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.zs.V():void");
    }

    public final String W() {
        boolean zY = Y();
        Context context = this.f111497e;
        if (zY) {
            String string = context.getString(R.string.nkf);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (!Z()) {
            return "";
        }
        String string2 = context.getString(R.string.nkg);
        kotlin.jvm.internal.o.d(string2);
        return string2;
    }

    public final oh5.l X(int i16) {
        LinkedList linkedList = this.K;
        if (linkedList == null) {
            return null;
        }
        Iterator it = linkedList.iterator();
        boolean z16 = false;
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            ur1 ur1Var = (ur1) ((u05) it.next()).getCustom(2);
            if (ur1Var != null && ur1Var.getInteger(0) == i16) {
                break;
            }
            i17++;
        }
        Integer numValueOf = Integer.valueOf(i17);
        int iIntValue = numValueOf.intValue();
        LinkedList linkedList2 = this.K;
        ji5.k kVarG = linkedList2 != null ? ph5.c0.g(linkedList2) : new ji5.k(0, 0);
        if (iIntValue <= kVarG.f280343e && kVarG.f280342d <= iIntValue) {
            z16 = true;
        }
        if (!z16) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue2 = numValueOf.intValue();
        Integer numValueOf2 = Integer.valueOf(iIntValue2);
        LinkedList linkedList3 = this.K;
        return new oh5.l(numValueOf2, linkedList3 != null ? (u05) ph5.n0.Y(linkedList3, iIntValue2) : null);
    }

    public final boolean Y() {
        LiveRoomControllerStore liveRoomControllerStore = this.H;
        return ((qe2.z2) liveRoomControllerStore.business(qe2.z2.class)).J3() || ((qe2.z2) liveRoomControllerStore.business(qe2.z2.class)).G3();
    }

    public final boolean Z() {
        y62.to toVar = (y62.to) this.H.controller(y62.to.class);
        return toVar != null && toVar.T3();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.e5j;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int w() {
        return 0;
    }
}
