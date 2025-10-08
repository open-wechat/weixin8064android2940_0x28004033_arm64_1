package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163978d;

    public f6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        this.f163978d = textStatusDoWhatActivityV2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        Editable text;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163978d;
        if (textStatusDoWhatActivityV2.P6()) {
            MMEditText mMEditText = textStatusDoWhatActivityV2.D;
            if (mMEditText == null || (text = mMEditText.getText()) == null || (string2 = text.toString()) == null || (string = wk5.n0.q0(string2).toString()) == null) {
                string = "";
            }
            textStatusDoWhatActivityV2.getClass();
            textStatusDoWhatActivityV2.f163603m = string;
            textStatusDoWhatActivityV2.U6().f309176h.f226110c++;
            TextStatusDoWhatActivityV2 textStatusDoWhatActivityV22 = this.f163978d;
            TextStatusDoWhatActivityV2.O6(textStatusDoWhatActivityV22, textStatusDoWhatActivityV22.P, false, textStatusDoWhatActivityV22.T, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$initCustomStatusView$1$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
