package com.tencent.mm.plugin.product.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallProductSubmitUI f144474d;

    public d1(MallProductSubmitUI mallProductSubmitUI) {
        this.f144474d = mallProductSubmitUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/product/ui/MallProductSubmitUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f144474d.f144442z;
        wVar.getClass();
        Intent intent = new Intent(wVar.f144560d, (Class<?>) MallProductReceiptUI.class);
        Activity activity = wVar.f144560d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(4);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/product/ui/MallProductHelper", "goEditInvoice", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/product/ui/MallProductSubmitUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
