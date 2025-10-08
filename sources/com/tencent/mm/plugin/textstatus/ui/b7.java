package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class b7 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f163803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f163804e;

    public b7(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, String str) {
        this.f163803d = textStatusDoWhatActivityV2;
        this.f163804e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showCustomDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f163803d;
        EditText editText = textStatusDoWhatActivityV2.f163614s1;
        String string = wk5.n0.q0(String.valueOf(editText != null ? editText.getText() : null)).toString();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        textStatusDoWhatActivityV2.f163603m = string;
        a64.d dVar = textStatusDoWhatActivityV2.f163604n;
        if (dVar != null) {
            String str = dVar.f1453e;
            if (str == null) {
                str = this.f163804e;
            }
            TextStatusDoWhatActivityV2.O6(textStatusDoWhatActivityV2, str, false, false, 6, null);
        } else {
            TextStatusDoWhatActivityV2.O6(textStatusDoWhatActivityV2, this.f163804e, false, false, 6, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivityV2$showCustomDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
