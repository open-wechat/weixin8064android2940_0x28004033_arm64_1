package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import java.util.ArrayList;
import nt0.n8;

/* loaded from: classes13.dex */
public class j6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f134410d;

    public j6(l6 l6Var) {
        this.f134410d = l6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/TalkUIController$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l6 l6Var = this.f134410d;
        l6Var.f134451y.l(0, 0);
        ((com.tencent.mm.booter.notification.x) n8.f()).f(42);
        l6Var.f134449w.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/TalkUIController$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
