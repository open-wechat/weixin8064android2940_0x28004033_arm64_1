package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class h1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lq3.i f152525d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TVInfoUI f152526e;

    public h1(TVInfoUI tVInfoUI, lq3.i iVar) {
        this.f152526e = tVInfoUI;
        this.f152525d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/shake/ui/TVInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        lq3.i iVar = this.f152525d;
        g0Var.c(10987, 2, iVar.field_playstatid, "", "");
        TVInfoUI.M6(this.f152526e, iVar.field_playurl);
        ie0.a.h(this, "com/tencent/mm/plugin/shake/ui/TVInfoUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
