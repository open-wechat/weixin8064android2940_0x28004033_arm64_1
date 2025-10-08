package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class q6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r6 f177344d;

    public q6(v6 v6Var, r6 r6Var) {
        this.f177344d = r6Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f177344d.a(3, null);
    }
}
