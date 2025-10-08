package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j5 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f197177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f197178e;

    public j5(m5 m5Var, View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.f197178e = m5Var;
        this.f197177d = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/MMListMenuHelper$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        m5 m5Var = this.f197178e;
        m5Var.f197259m.clear();
        this.f197177d.onCreateContextMenu(m5Var.f197259m, view, null);
        m5Var.f197255f = new i5(this);
        m5Var.f197254e.M1 = true;
        m5Var.d();
        ie0.a.i(true, this, "com/tencent/mm/ui/tools/MMListMenuHelper$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
