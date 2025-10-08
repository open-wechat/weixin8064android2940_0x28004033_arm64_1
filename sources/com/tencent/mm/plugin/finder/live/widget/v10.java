package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import java.util.ArrayList;
import wq4.ok1;
import wq4.qx2;
import wq4.vx2;

/* loaded from: classes3.dex */
public final class v10 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k20 f113366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ok1 f113367e;

    public v10(k20 k20Var, ok1 ok1Var) {
        this.f113366d = k20Var;
        this.f113367e = ok1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        vx2 vx2Var;
        ViewGroup viewGroup;
        View view2;
        vx2 vx2Var2;
        vx2 vx2Var3;
        vx2 vx2Var4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$refreshBottomSheetText$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k20 k20Var = this.f113366d;
        k20Var.getClass();
        ok1 ok1Var = this.f113367e;
        qx2 qx2Var = (qx2) ok1Var.getCustom(7);
        if (qx2Var != null && (vx2Var = (vx2) qx2Var.getCustom(10)) != null) {
            int integer = 0;
            if (vx2Var.getString(0) != null) {
                j11.w0 w0Var = new j11.w0();
                qx2 qx2Var2 = (qx2) ok1Var.getCustom(7);
                String string = null;
                w0Var.f275952b = (qx2Var2 == null || (vx2Var4 = (vx2) qx2Var2.getCustom(10)) == null) ? null : vx2Var4.getString(0);
                qx2 qx2Var3 = (qx2) ok1Var.getCustom(7);
                if (qx2Var3 != null && (vx2Var3 = (vx2) qx2Var3.getCustom(10)) != null) {
                    integer = vx2Var3.getInteger(2);
                }
                w0Var.f275954c = integer;
                md2.k4 k4Var = md2.k4.f304092a;
                if (k4Var.v0() != 0) {
                    w0Var.f275954c = k4Var.v0();
                }
                qx2 qx2Var4 = (qx2) ok1Var.getCustom(7);
                if (qx2Var4 != null && (vx2Var2 = (vx2) qx2Var4.getCustom(10)) != null) {
                    string = vx2Var2.getString(1);
                }
                w0Var.f275960f = string;
                w0Var.f275967k = 1205;
                w0Var.f275965i = new l10(ok1Var);
                com.tencent.mm.ui.widget.dialog.v1 v1Var = k20Var.f112276o;
                int width = -1;
                int height = (v1Var == null || (view2 = v1Var.f198618f) == null) ? -1 : view2.getHeight();
                com.tencent.mm.ui.widget.dialog.v1 v1Var2 = k20Var.f112276o;
                if (v1Var2 != null && (viewGroup = v1Var2.B) != null) {
                    width = viewGroup.getWidth();
                }
                int i16 = width;
                h21.z1 z1Var = h21.z1.f258425e;
                ViewGroup viewGroup2 = k20Var.f112262a;
                w0Var.G = new HalfScreenConfig(true, height, z1Var, true, new HalfScreenConfig.BackgroundShapeConfig(is4.a.f(viewGroup2.getContext(), R.dimen.f36490c9), true, true, false, false, 24, null), false, new HalfScreenConfig.CloseWhenClickEmptyAreaConfig(viewGroup2.getContext().getClass().getName(), k20Var.f112264c.v0() ? z1Var : h21.z1.f258424d), h21.a2.f258102f, false, false, null, h21.f2.f258170e, false, true, null, false, 0, null, 0, height, i16, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -9976800, 2047, null);
                w0Var.K = new f10(k20Var);
                ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(viewGroup2.getContext(), w0Var);
                k20Var.N = w0Var;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorGameTeamWidget$refreshBottomSheetText$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
