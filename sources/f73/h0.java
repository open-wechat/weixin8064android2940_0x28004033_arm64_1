package f73;

import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes7.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226423d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h42.a f226424e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(FinderStreamMonitorView finderStreamMonitorView, h42.a aVar) {
        super(0);
        this.f226423d = finderStreamMonitorView;
        this.f226424e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        long j16 = ((h42.s) this.f226424e).f258972k;
        FinderStreamMonitorView finderStreamMonitorView = this.f226423d;
        finderStreamMonitorView.f140664m = j16;
        FinderStreamMonitorView.f(finderStreamMonitorView);
        finderStreamMonitorView.getRecyclerView().post(new g0(finderStreamMonitorView));
        return oh5.f0.f319900a;
    }
}
