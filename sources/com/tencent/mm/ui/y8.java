package com.tencent.mm.ui;

import android.content.DialogInterface;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class y8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnClickListener f199216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f199217e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a9 f199218f;

    public y8(a9 a9Var, DialogInterface.OnClickListener onClickListener, boolean z16) {
        this.f199218f = a9Var;
        this.f199216d = onClickListener;
        this.f199217e = z16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/LiteDependDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a9 a9Var = this.f199218f;
        DialogInterface.OnClickListener onClickListener = this.f199216d;
        if (onClickListener != null) {
            onClickListener.onClick(a9Var, -1);
        }
        if (this.f199217e) {
            a9Var.dismiss();
        }
        ie0.a.h(this, "com/tencent/mm/ui/LiteDependDialog$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
