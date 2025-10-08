package com.tencent.mm.ui.widget.dialog;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class y1 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f198657d;

    public y1(v1 v1Var, View view) {
        this.f198657d = view;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f198657d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/widget/dialog/MMCustomHalfBottomDialog$3", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/widget/dialog/MMCustomHalfBottomDialog$3", "invoke", "()Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return oh5.f0.f319900a;
    }
}
