package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f193727d;

    public d1(e1 e1Var) {
        this.f193727d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e1 e1Var = this.f193727d;
        ContactCountView contactCountView = e1Var.f193750d;
        TextView textView = contactCountView.f193424e;
        if (textView != null) {
            if (contactCountView.f193428i == 1) {
                Resources resources = contactCountView.getContext().getResources();
                int i16 = e1Var.f193750d.f193426g;
                textView.setText(resources.getQuantityString(R.plurals.f45638b, i16, Integer.valueOf(i16)));
            } else {
                Resources resources2 = contactCountView.getContext().getResources();
                int i17 = e1Var.f193750d.f193426g;
                textView.setText(resources2.getQuantityString(R.plurals.f45637a, i17, Integer.valueOf(i17)));
            }
        }
        ContactCountView contactCountView2 = e1Var.f193750d;
        contactCountView2.setVisible(contactCountView2.f193427h);
    }
}
