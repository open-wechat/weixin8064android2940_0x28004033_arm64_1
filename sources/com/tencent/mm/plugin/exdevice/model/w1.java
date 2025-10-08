package com.tencent.mm.plugin.exdevice.model;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class w1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f93539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f93540e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2 f93541f;

    public w1(a2 a2Var, h2 h2Var, z1 z1Var) {
        this.f93541f = a2Var;
        this.f93539d = h2Var;
        this.f93540e = z1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.n().f345592b.d(this.f93539d);
        a2 a2Var = this.f93541f;
        ProgressDialog progressDialog = a2Var.f93301d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        a2Var.f93302e = false;
        z1 z1Var = this.f93540e;
        if (z1Var != null) {
            z1Var.a(false);
        }
        a2Var.f93301d = null;
    }
}
