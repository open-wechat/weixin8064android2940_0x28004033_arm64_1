package com.tencent.mm.plugin.address.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class d0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceQrcodeTextView f70160d;

    public d0(InvoiceQrcodeTextView invoiceQrcodeTextView) {
        this.f70160d = invoiceQrcodeTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/InvoiceQrcodeTextView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int rawX = (int) motionEvent.getRawX();
        InvoiceQrcodeTextView invoiceQrcodeTextView = this.f70160d;
        invoiceQrcodeTextView.f70075p = rawX;
        invoiceQrcodeTextView.f70076q = (int) motionEvent.getRawY();
        ie0.a.i(false, this, "com/tencent/mm/plugin/address/ui/InvoiceQrcodeTextView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
