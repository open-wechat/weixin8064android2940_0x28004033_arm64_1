package com.tencent.mm.plugin.exdevice.model;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class a3 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ f3 f93305d;

    public a3(f3 f3Var) {
        this.f93305d = f3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f93305d.f93358k = true;
    }
}
