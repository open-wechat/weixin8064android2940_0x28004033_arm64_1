package com.tencent.mm.plugin.scanner.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class h implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ k f150218d;

    public h(k kVar) {
        this.f150218d = kVar;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/DescriptionTextPreference$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            k kVar = this.f150218d;
            kVar.N.setVisibility(4);
            kVar.M.setMaxLines(2000);
            kVar.P = true;
            j jVar = kVar.W;
            if (jVar != null) {
                String str = kVar.f186190q;
                Boolean bool = Boolean.TRUE;
                s0 s0Var = (s0) jVar;
                if (str != null && str.length() > 0) {
                    s0Var.f150283a.B.put(str, bool);
                }
                com.tencent.mm.ui.base.preference.r rVar = ((s0) kVar.W).f150283a.f149964e;
                if (rVar != null) {
                    ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
                }
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/scanner/ui/DescriptionTextPreference$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
