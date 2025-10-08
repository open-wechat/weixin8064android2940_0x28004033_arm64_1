package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ c f93859d;

    public b(c cVar) {
        this.f93859d = cVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.modelbase.s1 s1Var = rg0.j1.n().f345592b;
        c cVar = this.f93859d;
        s1Var.d(cVar.f93868e.f93630r);
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = cVar.f93868e;
        exdeviceAddDataSourceUI.f93630r = null;
        u uVarA = exdeviceAddDataSourceUI.f93621f.a(cVar.f93867d);
        if (uVarA != null) {
            uVarA.f94140e = v.NORMAL;
        }
    }
}
