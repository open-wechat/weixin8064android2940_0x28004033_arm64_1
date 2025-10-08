package com.tencent.mm.ui.tools;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class h5 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f197149d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f197150e;

    public h5(m5 m5Var, View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.f197150e = m5Var;
        this.f197149d = onCreateContextMenuListener;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/MMListMenuHelper$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        m5 m5Var = this.f197150e;
        m5Var.f197259m.clear();
        this.f197149d.onCreateContextMenu(m5Var.f197259m, view, null);
        m5Var.f197255f = new g5(this);
        m5Var.f197254e.M1 = true;
        m5Var.d();
        if (m5Var.f197259m.size() > 0) {
            ie0.a.i(true, this, "com/tencent/mm/ui/tools/MMListMenuHelper$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
            return true;
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/tools/MMListMenuHelper$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
