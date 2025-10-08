package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Application;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.RecentWatchItemConvertFactory;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes9.dex */
public class h4 extends c75.r {

    /* renamed from: e */
    public final rg2.y2 f114777e;

    /* renamed from: f */
    public final rg2.j f114778f;

    /* renamed from: g */
    public o55.r f114779g;

    /* renamed from: h */
    public sg2.e f114780h;

    /* renamed from: i */
    public al2 f114781i;

    /* renamed from: m */
    public final yc2.d f114782m;

    public h4(rg2.y2 outsideEventListener, rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideEventListener, "outsideEventListener");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        this.f114777e = outsideEventListener;
        this.f114778f = outsideOperator;
        this.f114782m = new yc2.d();
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6y;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0048  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r21, c75.c r22, int r23, int r24, boolean r25, java.util.List r26) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.h4.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        al2 al2VarJ3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).J3();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        this.f114780h = new sg2.e(al2VarJ3, (MMActivity) context, null, 0, this.f114778f);
        this.f114781i = al2VarJ3;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.lqa);
        if (wxRecyclerView != null) {
            c75.o.b(wxRecyclerView, new b4(holder, this), c4.f114688d);
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RecentWatchListConvert", "#onViewRecycled holder=" + holder, null);
        n(holder);
    }

    public final void n(c75.s0 s0Var) {
        WxRecyclerView wxRecyclerView;
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof u3)) {
            u3 u3Var = (u3) obj;
            WxRecyclerView wxRecyclerView2 = u3Var.f115023a;
            if (wxRecyclerView2 != null) {
                wxRecyclerView2.setAdapter(new tg2.n(new RecentWatchItemConvertFactory(), new ArrayList()));
            }
            rg2.x2 x2Var = u3Var.f115024b;
            if (x2Var != null) {
                ((ArrayList) this.f114777e.f345857a).remove(x2Var);
            }
            androidx.recyclerview.widget.t2 t2Var = u3Var.f115025c;
            if (t2Var != null && (wxRecyclerView = u3Var.f115023a) != null) {
                wxRecyclerView.U0(t2Var);
            }
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = u3Var.f115026d;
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

    public final void o(int i16, long j16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("press_liveid", j16);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        com.tencent.mm.sdk.platformtools.m2.j("LiveScrollReportUtils", "optionPanelReport json: " + jSONObject, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.E1, strR, 0L, null, null, null, null, null, 252, null);
    }
}
