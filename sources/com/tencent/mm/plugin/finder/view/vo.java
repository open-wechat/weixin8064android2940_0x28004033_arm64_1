package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class vo implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f125204d;

    /* renamed from: e */
    public final /* synthetic */ ap f125205e;

    /* renamed from: f */
    public final /* synthetic */ EditText f125206f;

    public vo(TextView textView, ap apVar, EditText editText) {
        this.f125204d = textView;
        this.f125205e = apVar;
        this.f125206f = editText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/LiveChargeInputCoinValueBottomPage$getView$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f125204d.isEnabled()) {
            EditText editText = this.f125206f;
            String string = editText.getText().toString();
            ap apVar = this.f125205e;
            if (ap.e(apVar, string)) {
                mo moVar = apVar.f123826e;
                int i16 = Integer.parseInt(editText.getText().toString());
                to toVar = ((so) moVar).f125025a;
                toVar.f125097b.invoke(Integer.valueOf(i16));
                com.tencent.mm.ui.widget.dialog.v1 v1Var = toVar.f125098c;
                if (v1Var != null) {
                    v1Var.o();
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/LiveChargeInputCoinValueBottomPage$getView$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
