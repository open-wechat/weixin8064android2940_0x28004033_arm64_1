package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f163999d;

    public g9(TextStatusEditActivity textStatusEditActivity) {
        this.f163999d = textStatusEditActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextStatusEditActivity textStatusEditActivity = this.f163999d;
        textStatusEditActivity.getClass();
        Editable text = textStatusEditActivity.Z6().getText();
        if (text != null) {
            text.insert(textStatusEditActivity.Z6().getSelectionStart(), textStatusEditActivity.getContext().getString(R.string.jo7));
        }
        textStatusEditActivity.Z6().requestFocus();
        Object systemService = textStatusEditActivity.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(textStatusEditActivity.Z6(), 0);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        AppCompatActivity context = textStatusEditActivity.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        e64.h2 h2Var = (e64.h2) ((y80.e) eVar).ya(context, 8, e64.h2.class);
        if (h2Var != null) {
            h2Var.D++;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditActivity$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
