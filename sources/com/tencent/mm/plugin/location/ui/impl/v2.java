package com.tencent.mm.plugin.location.ui.impl;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class v2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f136237d;

    public v2(p2 p2Var) {
        this.f136237d = p2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f136237d.K = false;
    }
}
