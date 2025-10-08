package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class d0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f163865d;

    public d0(e0 e0Var) {
        this.f163865d = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/MMCardDialog$initUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y1 y1Var = (y1) this.f163865d;
        y1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.MultipleTextStatusCardDialog", "dismissBySpace: ", null);
        y1Var.dismiss();
        s44.n0 n0VarB = y1Var.b();
        if (n0VarB != null) {
            ((e3) n0VarB).j3(101L);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/MMCardDialog$initUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
