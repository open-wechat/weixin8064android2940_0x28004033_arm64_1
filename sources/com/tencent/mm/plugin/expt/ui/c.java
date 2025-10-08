package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class c implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptAppDebugUI f94289d;

    public c(ExptAppDebugUI exptAppDebugUI) {
        this.f94289d = exptAppDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExptAppDebugUI exptAppDebugUI = this.f94289d;
        ExptAppDebugUI.L6(exptAppDebugUI, x8.O(exptAppDebugUI.e.getText().toString().trim(), 0));
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
