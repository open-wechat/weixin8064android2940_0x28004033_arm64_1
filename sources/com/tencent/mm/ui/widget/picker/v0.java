package com.tencent.mm.ui.widget.picker;

import android.widget.CalendarView;

/* loaded from: classes14.dex */
public class v0 implements CalendarView.OnDateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f198932a;

    public v0(w0 w0Var) {
        this.f198932a = w0Var;
    }

    @Override // android.widget.CalendarView.OnDateChangeListener
    public void onSelectedDayChange(CalendarView calendarView, int i16, int i17, int i18) {
        w0 w0Var = this.f198932a;
        w0Var.d(i16, i17, i18);
        w0Var.i();
        w0Var.f198925a.sendAccessibilityEvent(4);
    }
}
