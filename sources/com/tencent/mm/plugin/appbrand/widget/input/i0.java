package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class i0 extends y45.b2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f86231d;

    public i0(p0 p0Var) {
        this.f86231d = p0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        p0 p0Var = this.f86231d;
        WeakReference weakReference = p0Var.f86339o;
        if (weakReference == null || weakReference.get() == null || p0Var.f86341q == null) {
            return;
        }
        p0Var.r();
        if (l5.d(editable)) {
            return;
        }
        p0Var.f86349y.a(p0Var.f86341q.getEditableText(), p0Var.f86350z);
    }
}
