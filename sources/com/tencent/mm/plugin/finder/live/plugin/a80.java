package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveFixClickIssueRecyclerView;
import com.tencent.mm.ui.MMActivity;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONException;
import wq4.is5;

/* loaded from: classes3.dex */
public final class a80 extends i {

    /* renamed from: p */
    public final aj0.c f105941p;

    /* renamed from: q */
    public final String f105942q;

    /* renamed from: r */
    public uk2.h1 f105943r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a80(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f105941p = statusMonitor;
        this.f105942q = "Finder.LiveShoppingListPlugin";
        if (md2.k4.f304092a.A1() && ((zd2.v0) P0(zd2.v0.class)).O4) {
            root.setElevation(root.getContext().getResources().getDimensionPixelSize(R.dimen.a43));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "FinderLiveShoppingListPlugin init!", null);
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        List listT;
        qb2.dd ddVar;
        uk2.h1 h1Var = this.f105943r;
        if (h1Var == null || i16 != 1013) {
            return;
        }
        if (i17 != -1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "onActivityResult:REQUEST_MANAGER_PRODUCT,resultCode:" + i17, null);
            return;
        }
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("KEY_PRODUCTLIST") : null;
        List<byte[]> list = serializableExtra instanceof List ? (List) serializableExtra : null;
        if (list != null) {
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (byte[] bArr : list) {
                is5 is5Var = new is5();
                if (bArr == null) {
                    is5Var = null;
                } else {
                    try {
                        is5Var.parseFrom(bArr);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                arrayList.add(is5Var);
            }
            listT = ph5.n0.T(arrayList);
        } else {
            listT = null;
        }
        boolean booleanExtra = intent != null ? intent.getBooleanExtra("KEY_DELETE", false) : false;
        if (listT != null && (ddVar = h1Var.f373699g) != null) {
            Context context = h1Var.f373696d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) context;
            tb2.e eVar = h1Var.f373698f;
            ((qb2.e4) ddVar).W(mMActivity, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.v0) eVar.a(zd2.v0.class)).f444185n, md2.k4.f304092a.J(booleanExtra ? 102 : 101, new LinkedList(listT)), new uk2.g0(h1Var));
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "list:" + listT + ",delete:" + booleanExtra, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        uk2.h1 h1Var = this.f105943r;
        if (h1Var != null) {
            String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
            String str = string != null ? string : "";
            if (kotlin.jvm.internal.o.b(str, "PORTRAIT_ACTION_FULL_SCREEN_MINIPRO")) {
                uk2.j0 j0Var = new uk2.j0(h1Var, obj, j16);
                Pattern pattern = ah0.v.f3296a;
                com.tencent.mm.sdk.platformtools.x3.i(j0Var, j16);
            } else if (kotlin.jvm.internal.o.b(str, "PORTRAIT_ACTION_HALF_SCREEN_MINIPRO")) {
                uk2.k0 k0Var = new uk2.k0(h1Var, obj, j16);
                Pattern pattern2 = ah0.v.f3296a;
                com.tencent.mm.sdk.platformtools.x3.i(k0Var, j16);
            }
        }
    }

    @Override // aj0.a
    public boolean B0() throws JSONException {
        if (u0() != 0) {
            return false;
        }
        uk2.h1 h1Var = this.f105943r;
        if (h1Var != null) {
            h1Var.t();
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void J0() {
        Context context = this.f3734d.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        s1(activity != null ? activity.getIntent() : null);
        uk2.h1 h1Var = this.f105943r;
        if (h1Var == null || !h1Var.y()) {
            return;
        }
        h1Var.A(null);
        i iVar = h1Var.f373700h;
        if (iVar != null) {
            ld2.u.n(iVar, null, null, new uk2.i(h1Var, false, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:174:0x00f8  */
    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M0(aj0.b r8, android.os.Bundle r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.a80.M0(aj0.b, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        uk2.h1 h1Var = this.f105943r;
        if (h1Var != null) {
            vk2.l1 l1Var = h1Var.M;
            l1Var.f383837x = null;
            l1Var.f383838y = null;
            l1Var.f383839z = null;
            l1Var.A = null;
            l1Var.B = null;
            vk2.a aVar = h1Var.N;
            aVar.f383709m = null;
            aVar.f383710n = null;
            vk2.l1 l1Var2 = h1Var.P;
            l1Var2.f383837x = null;
            l1Var2.f383838y = null;
            l1Var2.f383839z = null;
            l1Var2.A = null;
            l1Var2.B = null;
            wk2.u5 u5VarK = h1Var.k();
            Object value = ((oh5.n) u5VarK.f393105q).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((View) value).setOnClickListener(null);
            u5VarK.q().setOnClickListener(null);
            u5VarK.t().setOnClickListener(null);
            u5VarK.j().setOnClickListener(null);
            View view = h1Var.f373707q;
            if (view == null) {
                kotlin.jvm.internal.o.o("blankArea");
                throw null;
            }
            view.setOnClickListener(null);
            androidx.recyclerview.widget.s2 s2Var = h1Var.Y;
            if (s2Var != null) {
                h1Var.p().T0(s2Var);
            }
            h1Var.Y = null;
            h1Var.h().setOnVisibilityListener(null);
            l1Var.f383836w = null;
            aVar.getClass();
            l1Var2.f383836w = null;
            uk2.o2 o2Var = h1Var.I;
            if (o2Var != null && o2Var.f373802g != null) {
                FinderLiveFixClickIssueRecyclerView finderLiveFixClickIssueRecyclerView = o2Var.f373797b;
                finderLiveFixClickIssueRecyclerView.setTouchEventListener(null);
                finderLiveFixClickIssueRecyclerView.setConsumedTouchEnvent(false);
                o2Var.f373796a.k();
            }
            h1Var.I = null;
        }
        this.f105943r = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.g0) P0(zd2.g0.class)).I3();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void k1(Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f105942q, "clickEmptyAreaClose = " + (intent != null ? intent.getBooleanExtra("extra_start_by_half_screen_empty_area_click_scene", false) : false), null);
        s1(intent);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(Intent intent) {
        Activity activity;
        Intent intent2;
        Intent intent3;
        Intent intent4;
        int intExtra = intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0;
        ViewGroup viewGroup = this.f3734d;
        aj0.c cVar = this.f105941p;
        if (intExtra == 6) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", false);
            cVar.statusChange(aj0.b.Z1, bundle);
            Context context = viewGroup.getContext();
            activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null || (intent2 = activity.getIntent()) == null) {
                return;
            }
            intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            return;
        }
        if (intExtra == 17) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", false);
            bundle2.putBoolean("PARAM_FINDER_LIVE_SHOPPING_LOCATE_HOT_SALE_TAB", true);
            cVar.statusChange(aj0.b.Z1, bundle2);
            Context context2 = viewGroup.getContext();
            activity = context2 instanceof Activity ? (Activity) context2 : null;
            if (activity == null || (intent3 = activity.getIntent()) == null) {
                return;
            }
            intent3.putExtra("KEY_PARAMS_DO_ACTION", 0);
            return;
        }
        if (intExtra != 18) {
            return;
        }
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", false);
        bundle3.putBoolean("PARAM_FINDER_LIVE_SHOPPING_AUTO_SHOW_COUPON", true);
        cVar.statusChange(aj0.b.Z1, bundle3);
        Context context3 = viewGroup.getContext();
        activity = context3 instanceof Activity ? (Activity) context3 : null;
        if (activity == null || (intent4 = activity.getIntent()) == null) {
            return;
        }
        intent4.putExtra("KEY_PARAMS_DO_ACTION", 0);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f105942q, "FinderLiveShoppingListPlugin mount!", null);
        super.y0();
        uk2.h1 h1Var = new uk2.h1(this.f3734d, this.f105941p, S0(), V0(), this);
        this.f105943r = h1Var;
        uk2.d0 d0Var = new uk2.d0(h1Var);
        vk2.l1 l1Var = h1Var.M;
        h1Var.G(l1Var);
        vk2.a aVar = h1Var.N;
        aVar.f383709m = d0Var;
        aVar.f383710n = new uk2.z(h1Var);
        vk2.l1 l1Var2 = h1Var.P;
        l1Var2.f383837x = h1Var.X;
        l1Var2.f383838y = new uk2.t(h1Var);
        l1Var2.A = new uk2.u(h1Var);
        View view = h1Var.f373707q;
        if (view == null) {
            kotlin.jvm.internal.o.o("blankArea");
            throw null;
        }
        view.setOnClickListener(h1Var);
        View view2 = h1Var.D;
        if (view2 != null) {
            view2.setOnClickListener(h1Var);
        }
        View view3 = h1Var.B;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("goodListOfCouponBack");
            throw null;
        }
        view3.setOnClickListener(h1Var);
        View view4 = h1Var.C;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("secondaryPageBack");
            throw null;
        }
        view4.setOnClickListener(h1Var);
        uk2.v vVar = new uk2.v(h1Var);
        h1Var.p().P(vVar);
        h1Var.Y = vVar;
        h1Var.h().setOnVisibilityListener(new uk2.x(h1Var));
        l1Var.f383836w = h1Var;
        l1Var2.f383836w = h1Var;
        aVar.getClass();
        ViewGroup viewGroup = this.f3734d;
        Context context = viewGroup.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        Intent intent = activity != null ? activity.getIntent() : null;
        if ((intent != null && intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) == 8) || ((zd2.c6) P0(zd2.c6.class)).f443655p1) {
            if (intent != null) {
                intent.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
            ((zd2.c6) P0(zd2.c6.class)).G3(false);
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", false);
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOW_SHOP_FROM_SNS", true);
            this.f105941p.statusChange(aj0.b.Z1, bundle);
        }
        Context context2 = viewGroup.getContext();
        Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
        s1(activity2 != null ? activity2.getIntent() : null);
    }
}
