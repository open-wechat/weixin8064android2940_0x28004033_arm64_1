package com.tencent.mm.plugin.finder.live.widget;

import android.view.ViewGroup;
import com.tencent.mm.R;
import kotlin.coroutines.Continuation;
import wq4.o60;

/* loaded from: classes3.dex */
public final class xv implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ fw f113654d;

    public xv(fw fwVar) {
        this.f113654d = fwVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ViewGroup viewGroup;
        fw fwVar = this.f113654d;
        if (((kotlinx.coroutines.flow.g3) ((zd2.x0) fwVar.business(zd2.x0.class)).D).getValue() == o60.CREATELIVEPAGEMODE_SIMPLE_MODE) {
            fwVar.R3();
        }
        if (!fwVar.I3() && (viewGroup = (ViewGroup) fwVar.F3(R.id.t1i)) != null) {
            viewGroup.postDelayed(new dw(fwVar), 600L);
        }
        return oh5.f0.f319900a;
    }
}
