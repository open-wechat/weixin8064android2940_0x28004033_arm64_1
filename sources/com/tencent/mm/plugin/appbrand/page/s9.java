package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class s9 extends nb1.c {

    /* renamed from: d */
    public final /* synthetic */ ba f81989d;

    public s9(ba baVar) {
        this.f81989d = baVar;
    }

    @Override // nb1.c
    public void p() {
        WeakReference weakReference;
        View view;
        aa aaVarP;
        WeakReference weakReference2;
        View view2;
        ba baVar = this.f81989d;
        aa aaVarP2 = baVar.p(baVar.f81399i);
        float[] fArr = baVar.f81395e;
        if (aaVarP2 != null && (weakReference = aaVarP2.f81353a) != null && fArr != null && (view = (View) weakReference.get()) != null) {
            int i16 = baVar.f81399i;
            int i17 = baVar.f81394d;
            boolean z16 = aaVarP2.f81357e;
            if (i16 != i17 && (aaVarP = baVar.p(i17)) != null && (weakReference2 = aaVarP.f81353a) != null && (view2 = (View) weakReference2.get()) != null) {
                baVar.x(baVar.f81394d, fArr, view2.getVisibility(), Boolean.valueOf(z16), Boolean.FALSE);
            }
            int i18 = baVar.f81399i;
            baVar.f81394d = -1;
            baVar.f81399i = -1;
            baVar.x(i18, fArr, view.getVisibility(), Boolean.valueOf(z16), Boolean.FALSE);
        }
        kd kdVar = baVar.f81397g;
        if (kdVar != null) {
            kdVar.a();
            baVar.f81397g = null;
        }
    }
}
