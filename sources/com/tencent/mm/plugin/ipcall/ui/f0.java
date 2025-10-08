package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f134327d;

    public f0(m0 m0Var) {
        this.f134327d = m0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m0 m0Var = this.f134327d;
        Intent intent = new Intent(m0Var.f134457d, (Class<?>) IPCallDialUI.class);
        intent.putExtra("IPCallTalkUI_dialScene", 1);
        m0Var.f134457d.startActivityForResult(intent, 1001);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallAddressController$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
