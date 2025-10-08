package kk2;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public final class k extends l23.e {

    /* renamed from: d */
    public final x f290863d;

    public k(x service) {
        kotlin.jvm.internal.o.g(service, "service");
        this.f290863d = service;
    }

    @Override // l23.e
    public Activity B() {
        FrameLayout frameLayout = this.f290863d.f290885g;
        Context context = frameLayout != null ? frameLayout.getContext() : null;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }
}
