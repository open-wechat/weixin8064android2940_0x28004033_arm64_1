package com.tencent.mm.plugin.game.ui;

import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class w3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f133367d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameIndexWxagView f133368e;

    public w3(GameIndexWxagView gameIndexWxagView, int i16) {
        this.f133368e = gameIndexWxagView;
        this.f133367d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameIndexWxagView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof vv2.h6)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameIndexWxagView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        vv2.h6 h6Var = (vv2.h6) view.getTag();
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1079;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        GameIndexWxagView gameIndexWxagView = this.f133368e;
        ((oc) b5Var).Fa(gameIndexWxagView.getContext(), h6Var.f386472g, h6Var.f386469d, h6Var.f386474i, 0, h6Var.f386473h, appBrandStatObject);
        com.tencent.mm.game.report.l.f(gameIndexWxagView.getContext(), 10, 1025, 999, 30, h6Var.f386469d, this.f133367d, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameIndexWxagView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
