package com.tencent.mm.ui.widget.picker;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class h0 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f198874d;

    public h0(o0 o0Var) {
        this.f198874d = o0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f198874d.f198902a = null;
    }
}
