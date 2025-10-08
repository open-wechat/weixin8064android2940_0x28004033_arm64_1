package d35;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.lk;

/* loaded from: classes.dex */
public final class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j0 f207873d;

    public h0(j0 j0Var) {
        this.f207873d = j0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        ft4.f stateCenter;
        ft4.f stateCenter2;
        j0 j0Var = this.f207873d;
        BaseMvvmActivity baseMvvmActivityC3 = j0Var.C3();
        if (baseMvvmActivityC3 != null && (stateCenter2 = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter2.v(new x25.b());
        }
        int iE = lk.e(j0Var.getActivity(), R.dimen.dj);
        BaseMvvmActivity baseMvvmActivityC32 = j0Var.C3();
        if (baseMvvmActivityC32 == null || (stateCenter = baseMvvmActivityC32.getStateCenter()) == null) {
            return;
        }
        stateCenter.v(new x25.r(iE));
    }
}
