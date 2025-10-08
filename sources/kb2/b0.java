package kb2;

import android.os.Bundle;
import android.view.ViewGroup;
import zd2.k4;
import zd2.v0;

/* loaded from: classes.dex */
public final class b0 extends com.tencent.mm.plugin.finder.live.plugin.i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f288100p;

    /* renamed from: q, reason: collision with root package name */
    public final jb2.a f288101q;

    /* renamed from: r, reason: collision with root package name */
    public final lb2.k f288102r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f288100p = statusMonitor;
        this.f288101q = new jb2.f(this);
        this.f288102r = new lb2.k(root, this, S0(), new a0(this, root));
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 7) {
            ((k4) P0(k4.class)).f443883q.observe(this, new w(this));
            ((k4) P0(k4.class)).f443878i.observe(this, new x(this));
            ((k4) P0(k4.class)).f443881o.observe(this, new y(this));
        } else if (iOrdinal == 27 || iOrdinal == 28) {
            K0(8);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f288102r.f297366g.clear();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
