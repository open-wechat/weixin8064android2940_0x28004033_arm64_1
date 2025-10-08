package com.tencent.mm.plugin.finder.live.widget;

import android.view.MotionEvent;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class zi implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f113801d;

    public zi(WeakReference rWidget) {
        kotlin.jvm.internal.o.g(rWidget, "rWidget");
        this.f113801d = rWidget;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        ej ejVar = (ej) this.f113801d.get();
        if (ejVar != null) {
            if (motionEvent != null && motionEvent.getAction() == 0) {
                ejVar.f111702a.u1();
            }
        }
        return oh5.f0.f319900a;
    }
}
