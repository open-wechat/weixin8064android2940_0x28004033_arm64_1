package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class z1 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f198662d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d2 f198663e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v1 f198664f;

    public z1(v1 v1Var, View view, d2 d2Var) {
        this.f198664f = v1Var;
        this.f198662d = view;
        this.f198663e = d2Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f198662d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMCustomHalfBottomDialog$4", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/widget/dialog/MMCustomHalfBottomDialog$4", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        d2 d2Var = this.f198663e;
        d2Var.b();
        d2Var.f198375d = null;
        v1 v1Var = this.f198664f;
        v1Var.D.remove(d2Var);
        v1Var.C.removeView(this.f198662d);
        return oh5.f0.f319900a;
    }
}
