package com.tencent.mm.ui.widget.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes10.dex */
public class k3 {

    /* renamed from: a, reason: collision with root package name */
    public Context f198503a;

    /* renamed from: b, reason: collision with root package name */
    public final e f198504b = new e();

    public k3(Context context) {
        this.f198503a = context;
    }

    public o3 a() {
        x3 x3Var;
        o3 o3Var = new o3(this.f198503a);
        e eVar = this.f198504b;
        int i16 = eVar.f198382a;
        if (i16 != 0) {
            o3Var.f198544p = i16;
            o3Var.d();
        }
        int i17 = eVar.f198383b;
        if (i17 != 0) {
            o3Var.f198545q = i17;
            o3Var.e();
        }
        x3 x3Var2 = o3Var.f198535d;
        if (x3Var2 != null) {
            x3Var2.setCancelable(eVar.f198384c);
            o3Var.f198535d.f198654h = eVar.f198384c;
        }
        CharSequence charSequence = eVar.f198386e;
        if (charSequence != null) {
            o3Var.w(charSequence);
        }
        int i18 = eVar.f198387f;
        if (i18 != 0) {
            o3Var.v(i18);
        }
        CharSequence charSequence2 = eVar.f198388g;
        if (charSequence2 != null) {
            o3Var.q(charSequence2);
        }
        int i19 = eVar.f198389h;
        if (i19 != 0) {
            o3Var.i(i19);
        }
        View view = eVar.f198385d;
        if (view != null) {
            o3Var.j(view);
        }
        m3 m3Var = eVar.f198391j;
        if (m3Var != null) {
            o3Var.l(m3Var);
        }
        n3 n3Var = eVar.f198390i;
        if (n3Var != null) {
            o3Var.K = n3Var;
            k3 k3Var = o3Var.f198536e;
            if (k3Var != null) {
                k3Var.f198504b.f198390i = n3Var;
            }
        }
        DialogInterface.OnShowListener onShowListener = eVar.f198392k;
        if (onShowListener != null && (x3Var = o3Var.f198535d) != null) {
            x3Var.setOnShowListener(onShowListener);
        }
        return o3Var;
    }
}
