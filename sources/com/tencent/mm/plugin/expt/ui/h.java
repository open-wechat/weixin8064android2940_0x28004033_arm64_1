package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptAppDebugUI f94298d;

    public h(ExptAppDebugUI exptAppDebugUI) {
        this.f94298d = exptAppDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        ExptAppDebugUI exptAppDebugUI = this.f94298d;
        arrayList2.add(Integer.valueOf(exptAppDebugUI.p));
        oy1.e.Hb().Vc(0, arrayList2, null);
        oy1.e.Hb().ic(false);
        exptAppDebugUI.M6();
        exptAppDebugUI.m.setText(" del :" + exptAppDebugUI.p + " true");
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptAppDebugUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
