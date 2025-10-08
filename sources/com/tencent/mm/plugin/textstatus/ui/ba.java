package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class ba implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163808d;

    public ba(TextStatusEditActivity textStatusEditActivity) {
        this.f163808d = textStatusEditActivity;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        TextStatusEditActivity textStatusEditActivity = this.f163808d;
        textStatusEditActivity.Z6().removeTextChangedListener(this);
        View viewT6 = textStatusEditActivity.T6();
        textStatusEditActivity.getClass();
        viewT6.setEnabled(true);
        if (textStatusEditActivity.T6().isEnabled()) {
            View viewA7 = textStatusEditActivity.a7();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewA7, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$textWatcher$1", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA7.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewA7, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$textWatcher$1", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewA72 = textStatusEditActivity.a7();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewA72, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$textWatcher$1", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewA72.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewA72, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$textWatcher$1", "afterTextChanged", "(Landroid/text/Editable;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        nt1.m mVar = new nt1.m(String.valueOf(editable), (int) textStatusEditActivity.Z6().getPaint().getTextSize());
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        int iA = mVar.a(o3Var);
        String.valueOf(editable);
        if (iA > 2000) {
            textStatusEditActivity.Z6().setText(z05.d.a(textStatusEditActivity, mVar.b(2000, o3Var)));
            textStatusEditActivity.Z6().setSelection(textStatusEditActivity.Z6().getText().length());
            String string = textStatusEditActivity.getString(R.string.ith);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            textStatusEditActivity.F7(string);
            z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
            AppCompatActivity context = textStatusEditActivity.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
            if (h2Var != null) {
                h2Var.A++;
            }
        }
        textStatusEditActivity.Z6().addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
