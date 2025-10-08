package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.HeadLivingItemConvertFactory;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import wq4.al2;
import wq4.rv1;
import wq4.y22;
import wq4.ym2;

/* loaded from: classes9.dex */
public class l1 extends c75.r {

    /* renamed from: e */
    public final Context f114852e;

    /* renamed from: f */
    public final rg2.y2 f114853f;

    /* renamed from: g */
    public final rg2.j f114854g;

    /* renamed from: h */
    public ko2.s f114855h;

    /* renamed from: i */
    public final yc2.d f114856i;

    /* renamed from: m */
    public sg2.e f114857m;

    /* renamed from: n */
    public al2 f114858n;

    /* renamed from: o */
    public final oh5.g f114859o;

    public l1(Context context, rg2.y2 outsideEventListener, rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(outsideEventListener, "outsideEventListener");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        this.f114852e = context;
        this.f114853f = outsideEventListener;
        this.f114854g = outsideOperator;
        this.f114856i = new yc2.d();
        this.f114859o = oh5.h.a(new y0(this));
    }

    public static final void n(l1 l1Var, c75.s0 s0Var, ug2.l lVar) {
        String username;
        y22 y22Var;
        rv1 rv1Var;
        l1Var.getClass();
        lf0.g gVar = new lf0.g();
        gVar.s("Noticeid", (lVar == null || (y22Var = lVar.f372859d) == null || (rv1Var = (rv1) y22Var.getCustom(0)) == null) ? null : rv1Var.getString(4));
        gVar.s("style", Integer.valueOf(lVar.f372863h ? 1 : 2));
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        l1Var.r("main_page_notice_card", string, false);
        y22 y22Var2 = lVar.f372859d;
        FinderContact finderContact = (FinderContact) y22Var2.getCustom(1);
        FinderContact finderContact2 = (FinderContact) y22Var2.getCustom(1);
        String str = (finderContact2 == null || (username = finderContact2.getUsername()) == null) ? "" : username;
        rv1 rv1Var2 = (rv1) y22Var2.getCustom(0);
        al2 al2Var = l1Var.f114858n;
        if (finderContact == null || rv1Var2 == null || al2Var == null) {
            return;
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        boolean z16 = lVar.f372863h;
        k1 k1Var = new k1(l1Var, str, rv1Var2);
        ko2.s sVar = l1Var.f114855h;
        if (sVar != null) {
            lf0.g gVar2 = new lf0.g();
            gVar2.o("style", z16 ? 1 : 2);
            sVar.f292691b = str;
            sVar.f292690a = 265;
            sVar.f292692c = activity;
            sVar.f292693d = al2Var;
            sVar.f292694e = rv1Var2;
            sVar.f292695f = 1L;
            sVar.f292696g = "";
            sVar.f292697h = 302;
            sVar.f292698i = k1Var;
            sVar.f292699j = gVar2;
        } else {
            sVar = new ko2.s(265, str, activity, al2Var, rv1Var2, 1L, "", 302, k1Var);
            l1Var.f114855h = sVar;
            lf0.g gVar3 = new lf0.g();
            gVar3.o("style", z16 ? 1 : 2);
            sVar.f292699j = gVar3;
        }
        ko2.n nVar = new ko2.n(sVar);
        l1Var.q().w(str, rv1Var2, null);
        String str2 = str;
        l1Var.q().x(new i1(s0Var, rv1Var2, l1Var, nVar, lVar));
        l1Var.q().F = new j1(rv1Var2);
        l1Var.q().u();
        lf0.g gVar4 = new lf0.g();
        ym2 ym2VarA = md2.o.a(rv1Var2);
        gVar4.h("coupon_id", ym2VarA != null ? ym2VarA.getString(1) : null);
        gVar4.o("style", lVar.f372863h ? 1 : 2);
        bv4.m mVarC = bv4.n0.c(y00.w0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y00.w0 w0Var = (y00.w0) mVarC;
        yc2.n4 n4Var = yc2.n4.f434172e;
        String string2 = rv1Var2.getString(3);
        String str3 = string2 == null ? "" : string2;
        String string3 = rv1Var2.getString(4);
        String string4 = gVar4.toString();
        Context context2 = l1Var.f114852e;
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        y00.w0.f4(w0Var, n4Var, str2, 0L, 0, "265", null, null, null, null, str3, "", string3, string4, 0L, ((jz) zVar.a((AppCompatActivity) context2).a(jz.class)).f126830m, null, 33248, null);
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6o;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d9  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r28, c75.c r29, int r30, int r31, boolean r32, java.util.List r33) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.l1.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        p(holder);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.m8y);
        if (wxRecyclerView != null) {
            c75.o.b(wxRecyclerView, new f1(holder, this), g1.f114742d);
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingListConvert", "#onViewRecycled holder=" + holder, null);
        o(holder);
    }

    public final void o(c75.s0 s0Var) {
        WxRecyclerView wxRecyclerView;
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof x0)) {
            x0 x0Var = (x0) obj;
            WxRecyclerView wxRecyclerView2 = x0Var.f115063a;
            if (wxRecyclerView2 != null) {
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                wxRecyclerView2.setAdapter(new tg2.f(new HeadLivingItemConvertFactory((MMActivity) context, false, false, 0, false, 16, null), new ArrayList()));
            }
            rg2.x2 x2Var = x0Var.f115064b;
            if (x2Var != null) {
                ((ArrayList) this.f114853f.f345857a).remove(x2Var);
            }
            androidx.recyclerview.widget.t2 t2Var = x0Var.f115065c;
            if (t2Var != null && (wxRecyclerView = x0Var.f115063a) != null) {
                wxRecyclerView.U0(t2Var);
            }
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = x0Var.f115066d;
            if (activityLifecycleCallbacks != null) {
                Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
                Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                if (application != null) {
                    application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
                }
            }
        }
        s0Var.f20434h = null;
    }

    public final void p(c75.s0 s0Var) {
        if (this.f114858n == null || this.f114857m == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingListConvert", "reportContext:" + this.f114858n + ", nearbyLiveViewItemClick:" + this.f114857m, null);
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f114857m = new sg2.e(al2VarJ3, (MMActivity) context2, null, 0, this.f114854g);
            this.f114858n = al2VarJ3;
        }
    }

    public final ko2.e0 q() {
        return (ko2.e0) ((oh5.n) this.f114859o).getValue();
    }

    public final void r(String str, String str2, boolean z16) {
        Context context = this.f114852e;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) activity).a(jz.class)).J3();
            d05.z zVar2 = d05.z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA = zVar2.a((AppCompatActivity) activity).a(qh2.w.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            qh2.w wVar = (qh2.w) c1VarA;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HeadLivingListConvert", "optionIconReport: " + z16, null);
            if (z16) {
                wVar.C3("", al2VarJ3.getString(1), str, wk5.i0.r(str2, ",", ";", false));
            } else {
                wVar.D3(al2VarJ3.getString(1), str, wk5.i0.r(str2, ",", ";", false));
            }
        }
    }
}
