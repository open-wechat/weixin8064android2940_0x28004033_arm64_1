package com.tencent.mm.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class ca implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wa f186458d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y9 f186459e;

    public ca(y9 y9Var, wa waVar) {
        this.f186459e = y9Var;
        this.f186458d = waVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zOnTouch;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMActivityController$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (this.f186459e.f199239i) {
            View.OnTouchListener onTouchListener = this.f186458d.f197823p;
            zOnTouch = onTouchListener != null ? onTouchListener.onTouch(view, motionEvent) : false;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMActivityController", "callTouchCallback screen not enable.", null);
            zOnTouch = true;
        }
        ie0.a.i(zOnTouch, this, "com/tencent/mm/ui/MMActivityController$13", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zOnTouch;
    }
}
