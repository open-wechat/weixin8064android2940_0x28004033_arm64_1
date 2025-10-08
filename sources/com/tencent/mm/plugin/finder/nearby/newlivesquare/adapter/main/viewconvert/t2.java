package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.app.Application;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes9.dex */
public class t2 extends c75.r {
    public t2(rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6u;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.z item = (ug2.z) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        n(holder);
        r2 r2Var = new r2(this);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
        TextView textView = (TextView) holder.n(R.id.ho6);
        if (textView != null) {
            textView.setText(item.f372876d);
        }
        s2 s2Var = new s2(holder, this);
        Context applicationContext = com.tencent.mm.sdk.platformtools.a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(s2Var);
        }
        r2Var.f114969b = s2Var;
        holder.f20434h = r2Var;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        com.tencent.mm.sdk.platformtools.m2.j("LivingTitleConvert", "#onViewRecycled holder=" + holder, null);
        n(holder);
    }

    public final void n(c75.s0 s0Var) {
        Object obj = s0Var.f20434h;
        if (obj != null && (obj instanceof r2)) {
            r2 r2Var = (r2) obj;
            kotlinx.coroutines.y0.e(r2Var.f114968a, null, 1, null);
            Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = r2Var.f114969b;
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
