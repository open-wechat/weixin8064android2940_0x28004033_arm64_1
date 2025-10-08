package c35;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f19403d;

    public k(n nVar) {
        this.f19403d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        n nVar = this.f19403d;
        nVar.I3(6);
        BaseMvvmActivity baseMvvmActivityC3 = nVar.C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.v(new x25.b());
        }
        int iE = lk.e(nVar.getActivity(), R.dimen.f36539dj);
        BaseMvvmActivity baseMvvmActivityC32 = nVar.C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.r(iE));
    }
}
