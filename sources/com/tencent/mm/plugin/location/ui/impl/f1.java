package com.tencent.mm.plugin.location.ui.impl;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class f1 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f136140d;

    public f1(w1 w1Var) {
        this.f136140d = w1Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String string = charSequence.toString();
        w1 w1Var = this.f136140d;
        w1Var.K = string;
        w1Var.f136250p.b();
        w1Var.B.setVisibility(8);
        if (!x8.K0(w1Var.K)) {
            w1Var.f136264v1.setVisibility(0);
            w1Var.w(true);
            return;
        }
        w1Var.f136264v1.setVisibility(8);
        w1Var.f136259t.c();
        w1Var.f136259t.notifyDataSetChanged();
        w1Var.f136250p.removeFooterView(w1Var.f136253q);
        w1Var.q();
        w1Var.s(false);
        View view = w1Var.f136261u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$23", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/location/ui/impl/SelectPoiMapUI$23", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
