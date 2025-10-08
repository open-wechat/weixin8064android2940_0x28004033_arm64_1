package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class f5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z5 f142313d;

    public f5(z5 z5Var) {
        this.f142313d = z5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StringBuilder sb6 = new StringBuilder("onCancel, firstRenderTime:");
        z5 z5Var = this.f142313d;
        sb6.append(z5Var.f142770x);
        sb6.append(", firstRenderFrame:");
        sb6.append(z5Var.f142771y);
        sb6.append(", backFirstRenderTime:");
        sb6.append(z5Var.f142772z);
        sb6.append(", backFirstFrame:");
        sb6.append(z5Var.A);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerItemEditUIC", sb6.toString(), null);
        z5Var.f142771y = z5Var.A;
        z5Var.f142770x = z5Var.f142772z;
        w4 w4Var = z5Var.H;
        if (w4Var != null) {
            ((bb3.j0) w4Var).a(z5Var.B);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/uic/MusicMvMakerItemEditUIC$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
