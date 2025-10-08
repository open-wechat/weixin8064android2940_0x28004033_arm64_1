package com.tencent.mm.plugin.expt.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExptHitDebugUI f94312d;

    public t(ExptHitDebugUI exptHitDebugUI) {
        this.f94312d = exptHitDebugUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/expt/ui/ExptHitDebugUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        qy1.c cVarCb = oy1.e.Hb().cb(this.f94312d.q);
        if (cVarCb != null) {
            HashMap mapB = cVarCb.B();
            if (!mapB.isEmpty()) {
                Iterator it = mapB.keySet().iterator();
                if (it.hasNext()) {
                    oy1.e.Hb().Ka((String) it.next(), "", true);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/expt/ui/ExptHitDebugUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
