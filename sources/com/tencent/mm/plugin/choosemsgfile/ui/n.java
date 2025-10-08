package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.res.Resources;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f90246d;

    public n(o oVar) {
        this.f90246d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        o oVar = this.f90246d;
        oVar.f90248e.f90220p.startAnimation(AnimationUtils.loadAnimation(oVar.f90248e.getContext(), R.anim.bd));
        oVar.f90248e.f90220p.setVisibility(8);
    }
}
