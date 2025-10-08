package h42;

import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class f extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f258925a;

    public f(n nVar) {
        this.f258925a = nVar;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        n nVar = this.f258925a;
        n.b(nVar);
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onChanged", null);
        nVar.f258953q.removeMessages(0);
        nVar.f258953q.sendEmptyMessageDelayed(0, nVar.f258950n);
    }

    @Override // androidx.recyclerview.widget.e2
    public void c(int i16, int i17) {
        n nVar = this.f258925a;
        n.b(nVar);
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onItemRangeChanged " + i16 + ' ' + i17, null);
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119296xc).getValue()).p()).booleanValue()) {
            nVar.f258953q.removeMessages(1);
        } else {
            nVar.f258953q.removeMessages(0);
        }
        nVar.f258953q.sendEmptyMessageDelayed(1, nVar.f258950n);
    }

    @Override // androidx.recyclerview.widget.e2
    public void e(int i16, int i17) {
        n nVar = this.f258925a;
        n.b(nVar);
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onItemRangeInserted " + i16 + ' ' + i17, null);
        nVar.f258953q.removeMessages(0);
        nVar.f258953q.sendEmptyMessageDelayed(0, nVar.f258950n);
    }

    @Override // androidx.recyclerview.widget.e2
    public void f(int i16, int i17, int i18) {
        n nVar = this.f258925a;
        n.b(nVar);
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onItemRangeMoved " + i16 + ' ' + i17 + ' ' + i18, null);
        nVar.f258953q.removeMessages(0);
        nVar.f258953q.sendEmptyMessageDelayed(0, nVar.f258950n);
    }

    @Override // androidx.recyclerview.widget.e2
    public void g(int i16, int i17) {
        n nVar = this.f258925a;
        n.b(nVar);
        m2.j("Finder.FinderFeedFlowEventSubscriber", "onItemRangeRemoved " + i16 + ' ' + i17, null);
        nVar.f258953q.removeMessages(0);
        nVar.f258953q.sendEmptyMessageDelayed(0, nVar.f258950n);
    }
}
