package n62;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.MMPAGView;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;
import zd2.l0;
import zd2.v0;
import zd2.w;

/* loaded from: classes3.dex */
public final class h extends i {

    /* renamed from: p, reason: collision with root package name */
    public final MMPAGView f309162p;

    /* renamed from: q, reason: collision with root package name */
    public q2 f309163q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        o.g(root, "root");
        o.g(statusMonitor, "statusMonitor");
        K0(8);
        View viewFindViewById = root.findViewById(R.id.btu);
        o.f(viewFindViewById, "findViewById(...)");
        MMPAGView mMPAGView = (MMPAGView) viewFindViewById;
        this.f309162p = mMPAGView;
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(nl.f420402a.a(x5.X1));
        mMPAGView.setVisibility(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        ((l0) P0(l0.class)).f443903r = false;
        s1(false);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void m1() {
        ((l0) P0(l0.class)).f443898m.observe(this, new c(this));
        ((w) P0(w.class)).f444284o.observe(this, new e(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void s1(boolean z16) {
        m2.j("FinderLiveCheerAnimationPlugin", "hideCheerAnimation: " + u0(), null);
        MMPAGView mMPAGView = this.f309162p;
        if (z16) {
            if (mMPAGView.getVisibility() == 0) {
                this.f3734d.animate().alpha(0.0f).setDuration(1000L).setListener(new b(this)).start();
            } else {
                mMPAGView.n();
            }
            l0 l0Var = (l0) P0(l0.class);
            m2.j("LiveCheerAnimationSlice", "notifyCheerBtnAnimationShow", null);
            l0Var.f443899n.postValue(l0Var.f443897i.getValue());
        } else {
            mMPAGView.setVisibility(8);
            mMPAGView.n();
        }
        q2 q2Var = this.f309163q;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        ((l0) P0(l0.class)).f443903r = true;
    }
}
