package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class q3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ s3 f194189d;

    public q3(s3 s3Var) {
        this.f194189d = s3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/EnterpriseBizViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("enterprise_from_scene", 2);
        intent.putExtra("enterprise_biz_name", this.f194189d.f194226e);
        oq4.l.j(view.getContext(), "brandservice", ".ui.EnterpriseBizContactListUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/contact/EnterpriseBizViewItem$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
