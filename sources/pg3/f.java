package pg3;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import hg3.u;
import hg3.z;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class f implements w65.d {

    /* renamed from: d */
    public final z f327104d;

    /* renamed from: e */
    public TextView f327105e;

    /* renamed from: f */
    public RefreshLoadMoreLayout f327106f;

    /* renamed from: g */
    public BizProfileServiceInfoDrawer f327107g;

    /* renamed from: h */
    public FrameLayout f327108h;

    /* renamed from: i */
    public Context f327109i;

    public f(z presenter) {
        o.g(presenter, "presenter");
        this.f327104d = presenter;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        ((u) this.f327104d).d();
        h().t(this);
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        f fVar;
        z zVar = this.f327104d;
        if (!z16 || !z17) {
            if (z16 || !z17) {
                return;
            }
            ((u) zVar).d();
            return;
        }
        u uVar = (u) zVar;
        uVar.getClass();
        m2.j("MicroMsg.BizProfileServiceInfoDrawerPresenter", "onAttach", null);
        uVar.f261509m = this;
        h().l(true);
        g().getRecyclerView().setLayoutFrozen(false);
        if (!uVar.f261511o && (fVar = uVar.f261509m) != null) {
            RefreshLoadMoreLayout.I(fVar.g(), null, 1, null);
        }
        uVar.f261513q = true;
    }

    public final RefreshLoadMoreLayout g() {
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.f327106f;
        if (refreshLoadMoreLayout != null) {
            return refreshLoadMoreLayout;
        }
        o.o("rlLayout");
        throw null;
    }

    public final BizProfileServiceInfoDrawer h() {
        BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer = this.f327107g;
        if (bizProfileServiceInfoDrawer != null) {
            return bizProfileServiceInfoDrawer;
        }
        o.o("serviceInfoDrawer");
        throw null;
    }
}
