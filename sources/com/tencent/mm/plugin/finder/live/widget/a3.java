package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.la0;
import wq4.zy6;

/* loaded from: classes3.dex */
public final class a3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ zy6 f111212d;

    /* renamed from: e */
    public final /* synthetic */ f3 f111213e;

    /* renamed from: f */
    public final /* synthetic */ Context f111214f;

    public a3(zy6 zy6Var, f3 f3Var, Context context) {
        this.f111212d = zy6Var;
        this.f111213e = f3Var;
        this.f111214f = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterRecommendProductWidget$fillCards$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j11.w0 w0Var = new j11.w0();
        zy6 zy6Var = this.f111212d;
        la0 la0Var = (la0) zy6Var.getCustom(3);
        if (la0Var == null || (string = la0Var.getString(0)) == null) {
            string = "";
        }
        w0Var.f275952b = string;
        la0 la0Var2 = (la0) zy6Var.getCustom(3);
        if (la0Var2 == null || (string2 = la0Var2.getString(1)) == null) {
            string2 = "";
        }
        w0Var.f275960f = string2;
        w0Var.f275967k = 1205;
        md2.w wVar = md2.w.f304256a;
        f3 f3Var = this.f111213e;
        wVar.a(f3Var.f111755b.X().f355576a, "", w0Var);
        Context context = f3Var.f111754a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a((AppCompatActivity) context).c(pp2.s8.class))).I3(f3Var.f111755b.X().f355588m.getLong(0), w0Var);
        qb2.nc ncVar = qb2.nc.f334681a;
        tb2.e eVar = qb2.nc.E;
        if (eVar != null) {
            qb2.d4 d4Var = qb2.d4.f334257a;
            Context context2 = this.f111214f;
            kotlin.jvm.internal.o.d(context2);
            qb2.d4.n(d4Var, context2, eVar, w0Var, true, null, 16, null);
        }
        long j16 = zy6Var.getLong(0);
        f3Var.getClass();
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        lf0.g gVar = new lf0.g();
        gVar.o("commerceAction", 1028);
        gVar.p("productid", j16);
        yc2.p0.Pa(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAfterRecommendProductWidget$fillCards$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
