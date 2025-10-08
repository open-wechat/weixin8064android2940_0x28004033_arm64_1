package com.tencent.mm.plugin.appbrand.keylogger;

import android.app.DatePickerDialog;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ KeyStepAnalyserActivity f79278d;

    public e(KeyStepAnalyserActivity keyStepAnalyserActivity) {
        this.f79278d = keyStepAnalyserActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = KeyStepAnalyserActivity.f79227p;
        KeyStepAnalyserActivity keyStepAnalyserActivity = this.f79278d;
        keyStepAnalyserActivity.getClass();
        new DatePickerDialog(keyStepAnalyserActivity, new h(keyStepAnalyserActivity), keyStepAnalyserActivity.f79233m, keyStepAnalyserActivity.f79234n, keyStepAnalyserActivity.f79235o).show();
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/keylogger/KeyStepAnalyserActivity$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
