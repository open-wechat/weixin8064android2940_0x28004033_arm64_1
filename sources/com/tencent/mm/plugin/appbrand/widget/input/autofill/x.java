package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.database.DataSetObserver;

/* loaded from: classes12.dex */
public class x extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoFillListPopupWindowBase f86097a;

    public x(AutoFillListPopupWindowBase autoFillListPopupWindowBase, t tVar) {
        this.f86097a = autoFillListPopupWindowBase;
    }

    @Override // android.database.DataSetObserver
    public void onChanged() {
        AutoFillListPopupWindowBase autoFillListPopupWindowBase = this.f86097a;
        if (autoFillListPopupWindowBase.b()) {
            autoFillListPopupWindowBase.c();
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        this.f86097a.a();
    }
}
