package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptAppDebugUI f94285d;

    public b(ExptAppDebugUI exptAppDebugUI) {
        this.f94285d = exptAppDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        qy1.a aVarG;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExptAppDebugUI exptAppDebugUI = this.f94285d;
        String strTrim = exptAppDebugUI.o.getText().toString().trim();
        qy1.b bVarF = qy1.b.f();
        bVarF.getClass();
        int i17 = 0;
        try {
            i16 = bVarF.e().getInt(strTrim, 0);
        } catch (Exception unused) {
            i16 = 0;
        }
        if (i16 > 0 && (aVarG = bVarF.g(i16)) != null && aVarG.c()) {
            i17 = aVarG.f340896d;
        }
        ExptAppDebugUI.L6(exptAppDebugUI, i17);
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
