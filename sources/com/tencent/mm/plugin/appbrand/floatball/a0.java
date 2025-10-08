package com.tencent.mm.plugin.appbrand.floatball;

import android.widget.PopupWindow;

/* loaded from: classes6.dex */
public class a0 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.z f73636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f73637e;

    public a0(u uVar, com.tencent.mm.plugin.appbrand.page.z zVar) {
        this.f73637e = uVar;
        this.f73636d = zVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f73637e.c(this.f73636d);
    }
}
