package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivity f164078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f164079e;

    public j5(TextStatusDoWhatActivity textStatusDoWhatActivity, String str) {
        this.f164078d = textStatusDoWhatActivity;
        this.f164079e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity$showCustomDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusDoWhatActivity textStatusDoWhatActivity = this.f164078d;
        EditText editText = textStatusDoWhatActivity.f163591y;
        String string = wk5.n0.q0(String.valueOf(editText != null ? editText.getText() : null)).toString();
        textStatusDoWhatActivity.getClass();
        kotlin.jvm.internal.o.g(string, "<set-?>");
        textStatusDoWhatActivity.f163577h = string;
        a64.d dVar = textStatusDoWhatActivity.f163578i;
        String str = this.f164079e;
        if (dVar != null) {
            String str2 = dVar.f1453e;
            if (str2 != null) {
                str = str2;
            }
            TextStatusDoWhatActivity.L6(textStatusDoWhatActivity, str);
        } else {
            TextStatusDoWhatActivity.L6(textStatusDoWhatActivity, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusDoWhatActivity$showCustomDialog$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
