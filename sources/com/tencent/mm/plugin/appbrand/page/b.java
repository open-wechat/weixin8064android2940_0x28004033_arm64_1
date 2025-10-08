package com.tencent.mm.plugin.appbrand.page;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public class b implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f81370d;

    public b(a aVar) {
        this.f81370d = aVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ba baVar = this.f81370d.f81324p;
        baVar.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setSource(4098);
        Iterator it = ((ConcurrentLinkedDeque) baVar.f81393c).iterator();
        while (it.hasNext()) {
            View view2 = (View) ((aa) it.next()).f81353a.get();
            if (view2 != null) {
                view2.dispatchTouchEvent(motionEventObtain);
            }
        }
        motionEventObtain.recycle();
    }
}
