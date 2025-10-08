package com.tencent.mm.ui.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;

/* loaded from: classes14.dex */
public class q3 {

    /* renamed from: a, reason: collision with root package name */
    public r3 f198571a;

    /* renamed from: b, reason: collision with root package name */
    public Context f198572b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f198573c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f198574d;

    /* renamed from: e, reason: collision with root package name */
    public int f198575e;

    /* renamed from: f, reason: collision with root package name */
    public int f198576f;

    /* renamed from: g, reason: collision with root package name */
    public p3 f198577g = null;

    /* renamed from: h, reason: collision with root package name */
    public boolean f198578h = false;

    /* renamed from: i, reason: collision with root package name */
    public DialogInterface.OnDismissListener f198579i = null;

    /* renamed from: j, reason: collision with root package name */
    public DialogInterface.OnCancelListener f198580j = null;

    /* renamed from: k, reason: collision with root package name */
    public DialogInterface.OnShowListener f198581k = null;

    /* renamed from: l, reason: collision with root package name */
    public DialogInterface.OnKeyListener f198582l = null;

    public q3(Context context) {
        this.f198572b = context;
    }

    public r3 a() {
        r3 r3Var = new r3(this.f198572b, this.f198576f, this.f198575e);
        r3Var.setMessage(this.f198573c);
        r3Var.setCancelable(this.f198574d);
        r3Var.setOnCancelListener(this.f198580j);
        r3Var.setCanceledOnTouchOutside(false);
        r3Var.f198599h = this;
        this.f198571a = r3Var;
        return r3Var;
    }

    public final boolean b(Context context) {
        if (context instanceof Activity) {
            return true;
        }
        if (context instanceof ContextWrapper) {
            return b(((ContextWrapper) context).getBaseContext());
        }
        return false;
    }
}
