package com.tencent.mm.plugin.textstatus.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* renamed from: com.tencent.mm.plugin.textstatus.ui.if, reason: invalid class name */
/* loaded from: classes6.dex */
public final class Cif implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ jf f164070d;

    public Cif(jf jfVar) {
        this.f164070d = jfVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusTopicSquareScrollUIC$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        jf jfVar = this.f164070d;
        if (jfVar.f164098f != null) {
            jfVar.f164098f = null;
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/textstatus/ui/TextStatusTopicSquareScrollUIC$initView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
