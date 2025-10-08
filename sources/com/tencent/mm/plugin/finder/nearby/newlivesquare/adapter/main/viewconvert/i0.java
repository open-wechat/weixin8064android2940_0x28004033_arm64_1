package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Application;
import android.content.Context;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.BigBannerItemConvertFactory;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes9.dex */
public final class i0 extends c75.r {

    /* renamed from: e */
    public final rg2.y2 f114792e;

    /* renamed from: f */
    public final rg2.j f114793f;

    /* renamed from: g */
    public final yc2.d f114794g;

    /* renamed from: h */
    public sg2.e f114795h;

    /* renamed from: i */
    public al2 f114796i;

    public i0(rg2.y2 outsideEventListener, rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideEventListener, "outsideEventListener");
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        this.f114792e = outsideEventListener;
        this.f114793f = outsideOperator;
        this.f114794g = new yc2.d();
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6n;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x00dd  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r30, c75.c r31, int r32, int r33, boolean r34, java.util.List r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 728
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.i0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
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
        this.f114795h = new sg2.e(al2VarJ3, (MMActivity) context, null, 0, this.f114793f);
        this.f114796i = al2VarJ3;
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        WxRecyclerView wxRecyclerView = (WxRecyclerView) holder.n(R.id.m8s);
        if (wxRecyclerView != null) {
            c75.o.b(wxRecyclerView, new f0(holder, this), g0.f114741d);
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("BigBannerListConvert", "#onViewRecycled holder=" + holder, null);
        n(holder);
    }

    public final void n(c75.s0 s0Var) {
        WxRecyclerView wxRecyclerView;
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof x)) {
            x xVar = (x) obj;
            WxRecyclerView wxRecyclerView2 = xVar.f115057b;
            if (wxRecyclerView2 != null) {
                Context context = s0Var.f20431e;
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                wxRecyclerView2.setAdapter(new tg2.c(new BigBannerItemConvertFactory((MMActivity) context, false, false, 0, this.f114793f), new ArrayList()));
            }
            kotlinx.coroutines.y0.e(xVar.f115056a, null, 1, null);
            rg2.x2 x2Var = xVar.f115060e;
            if (x2Var != null) {
                ((ArrayList) this.f114792e.f345857a).remove(x2Var);
            }
            androidx.recyclerview.widget.t2 t2Var = xVar.f115058c;
            if (t2Var != null && (wxRecyclerView = xVar.f115057b) != null) {
                wxRecyclerView.U0(t2Var);
            }
            xVar.f115059d.b(null);
            fg2.i0 i0Var = xVar.f115061f;
            if (i0Var != null) {
                i0Var.o();
            }
            xVar.f115061f = null;
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = xVar.f115062g;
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
}
