package com.tencent.mm.plugin.address.ui;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class h0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InvoiceQrcodeTextView f70182d;

    public h0(InvoiceQrcodeTextView invoiceQrcodeTextView) {
        this.f70182d = invoiceQrcodeTextView;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/address/ui/InvoiceQrcodeTextView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        TextView textView = (TextView) view;
        if (textView.getText() != null) {
            CharSequence text = textView.getText();
            SpannableString spannableString = new SpannableString(text);
            spannableString.setSpan(new BackgroundColorSpan(textView.getContext().getResources().getColor(R.color.BW_0_Alpha_0_1)), 0, text.length(), 33);
            textView.setText(spannableString);
            o55.r rVar = new o55.r(textView.getContext(), textView);
            rVar.f316747u = new e0(this, textView);
            rVar.f316750x = new f0(this, textView);
            rVar.L = new g0(this, textView, text);
            InvoiceQrcodeTextView invoiceQrcodeTextView = this.f70182d;
            rVar.n(invoiceQrcodeTextView.f70075p, invoiceQrcodeTextView.f70076q);
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/address/ui/InvoiceQrcodeTextView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
