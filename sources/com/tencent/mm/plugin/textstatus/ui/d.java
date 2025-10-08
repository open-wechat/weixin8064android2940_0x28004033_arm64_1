package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomStatusView f163863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f163864e;

    public d(CustomStatusView customStatusView, Context context) {
        this.f163863d = customStatusView;
        this.f163864e = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = CustomStatusView.I;
        CustomStatusView customStatusView = this.f163863d;
        customStatusView.getClass();
        Object systemService = this.f163864e.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(customStatusView.f163472g, 0);
    }
}
