package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import com.tencent.mm.autogen.events.CancelScanTranslationEvent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class ub implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xb f95808d;

    public ub(xb xbVar) {
        this.f95808d = xbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/PhotoTransControl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vz1.f4 f4Var = this.f95808d.f95922e;
        if (f4Var != null) {
            f4Var.o2();
        }
        CancelScanTranslationEvent cancelScanTranslationEvent = new CancelScanTranslationEvent();
        dl.s1 s1Var = cancelScanTranslationEvent.f51374g;
        s1Var.f214039a = 1;
        s1Var.f214040b = this.f95808d.f95920c;
        cancelScanTranslationEvent.f51374g.getClass();
        cancelScanTranslationEvent.e();
        this.f95808d.b();
        this.f95808d.f95920c = 0;
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/PhotoTransControl$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
