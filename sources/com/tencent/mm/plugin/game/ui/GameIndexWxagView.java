package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameIndexWxagView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f132438d;

    /* renamed from: e, reason: collision with root package name */
    public int f132439e;

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f132440f;

    public GameIndexWxagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(1);
        this.f132438d = (LayoutInflater) getContext().getSystemService("layout_inflater");
        this.f132440f = this;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameIndexWxagView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getTag() == null || !(view.getTag() instanceof x3)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameIndexWxagView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        x3 x3Var = (x3) view.getTag();
        if (x3Var.f133394b == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameIndexWxagView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1079;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        Context context = getContext();
        vv2.h6 h6Var = x3Var.f133394b;
        ((oc) b5Var).Fa(context, h6Var.f386472g, h6Var.f386469d, h6Var.f386474i, 0, h6Var.f386473h, appBrandStatObject);
        com.tencent.mm.game.report.l.f(getContext(), 10, 1025, x3Var.f133393a, 30, h6Var.f386469d, this.f132439e, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameIndexWxagView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameIndexWxagView", "initView finished", null);
    }
}
