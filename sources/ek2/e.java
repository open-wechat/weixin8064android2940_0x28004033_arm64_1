package ek2;

import android.view.View;
import bk2.u1;
import bk2.y1;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.view.k0;
import java.util.ArrayList;
import pp2.qa;
import tw4.d5;
import wq4.dz3;
import xj2.k1;
import xj2.u0;
import yc2.f3;
import yc2.h0;
import yc2.x0;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f221903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dz3 f221904e;

    public e(h hVar, dz3 dz3Var) {
        this.f221903d = hVar;
        this.f221904e = dz3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y1 y1Var;
        d5 d5Var;
        u1 u1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayFragmentThumbView$setFragment$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qa qaVar = (qa) n0.c(qa.class);
        f3[] f3VarArr = f3.f433863d;
        String string = x0.b(x0.f434680a, null, 1, null).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((h0) qaVar).sd("watch_live_point_play", string);
        int i16 = h.f221910h;
        this.f221903d.getClass();
        u0 u0Var = k1.f424159r;
        Object obj = u0Var.a().f424166e;
        k0 k0Var = obj instanceof k0 ? (k0) obj : null;
        if (k0Var != null && (u1Var = (u1) k0Var.getPlugin(u1.class)) != null) {
            u1Var.v1(this.f221904e.getInteger(0), false);
        }
        Object obj2 = u0Var.a().f424166e;
        k0 k0Var2 = obj2 instanceof k0 ? (k0) obj2 : null;
        if (k0Var2 != null && (y1Var = (y1) k0Var2.getPlugin(y1.class)) != null && (d5Var = y1Var.f16814q.f118034q) != null) {
            d5Var.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayFragmentThumbView$setFragment$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
