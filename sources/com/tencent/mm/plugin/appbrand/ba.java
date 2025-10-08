package com.tencent.mm.plugin.appbrand;

import android.view.View;

/* loaded from: classes8.dex */
public class ba implements nb1.n {

    /* renamed from: a */
    public final View f72358a;

    /* renamed from: b */
    public final nb1.m[] f72359b;

    public ba(View mView) {
        kotlin.jvm.internal.o.g(mView, "mView");
        this.f72358a = mView;
        this.f72359b = new nb1.m[]{nb1.m.LANDSCAPE_SENSOR, nb1.m.LANDSCAPE_LOCKED, nb1.m.LANDSCAPE_LEFT, nb1.m.LANDSCAPE_RIGHT};
    }

    @Override // nb1.n
    public nb1.m a() {
        View view = this.f72358a;
        return view.getHeight() >= view.getWidth() ? nb1.m.PORTRAIT : nb1.m.LANDSCAPE_LOCKED;
    }

    @Override // nb1.n
    public void b(nb1.m mVar, nb1.l lVar) {
        if (mVar == null) {
            if (lVar != null) {
                lVar.a(null, false);
            }
        } else if (mVar == nb1.m.PORTRAIT) {
            if (lVar != null) {
                lVar.a(a(), a() == mVar);
            }
        } else {
            nb1.m[] mVarArr = this.f72359b;
            if (!ph5.z.E(mVarArr, mVar) || lVar == null) {
                return;
            }
            lVar.a(a(), ph5.z.E(mVarArr, a()));
        }
    }
}
