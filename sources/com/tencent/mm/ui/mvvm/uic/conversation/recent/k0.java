package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public final class k0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n0 f196160d;

    public k0(n0 n0Var) {
        this.f196160d = n0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        n0 n0Var = this.f196160d;
        BaseMvvmActivity baseMvvmActivityC3 = n0Var.C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.v(new x25.b());
        }
        int iE = lk.e(n0Var.getActivity(), R.dimen.dj);
        BaseMvvmActivity baseMvvmActivityC32 = n0Var.C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.r(iE));
    }
}
