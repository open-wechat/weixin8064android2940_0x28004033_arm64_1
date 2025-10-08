package com.tencent.mm.plugin.webview.core;

import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class o0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f171869d;

    public o0(q0 q0Var) {
        this.f171869d = q0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/core/BaseWebViewController$webPageOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent != null && motionEvent.getAction() == 0) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            q0 q0Var = this.f171869d;
            q0Var.f171883b0.f171990b = System.currentTimeMillis();
            Point point = q0Var.f171883b0.f171989a;
            point.x = x16;
            point.y = y16;
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/webview/core/BaseWebViewController$webPageOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
