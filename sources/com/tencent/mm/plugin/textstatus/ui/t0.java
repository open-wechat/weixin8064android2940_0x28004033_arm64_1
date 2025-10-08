package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f164326d;

    public t0(e1 e1Var) {
        this.f164326d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$addStatusListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = false;
        if (s44.r1.f()) {
            rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_TEXT_STATUS_NEW_TIPS_SHOW_BOOLEAN, false);
        }
        e1 e1Var = this.f164326d;
        ImageView imageView = e1Var.f163915x;
        if (imageView != null && imageView.getVisibility() == 0) {
            z16 = true;
        }
        f64.o oVar = f64.o.f226133a;
        if (z16) {
            String str = e1Var.U;
            if (str != null) {
                f64.o.f(oVar, 32L, str, null, 0L, null, 0L, 60, null);
                p64.i.a().S(str);
            }
            p64.i.a().R(nt0.kc.a() / 1000);
        } else {
            f64.o.f(oVar, 32L, "", null, 0L, null, 0L, 60, null);
        }
        new Bundle();
        s44.d1 d1Var = new s44.d1();
        d1Var.f218984h = e1Var.Y;
        d1Var.f218985i = e1Var.f163919z == null ? 3L : 4L;
        d1Var.f218999z = p64.i.a().G();
        s44.k1.f351836a.b(e1Var.f163895i, d1Var, null);
        f64.o.f(oVar, 16L, null, null, 0L, null, 0L, 62, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MoreTabCardView$addStatusListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
