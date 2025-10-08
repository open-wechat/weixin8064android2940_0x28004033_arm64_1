package f73;

import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import nt0.kc;

/* loaded from: classes12.dex */
public final class w implements a {

    /* renamed from: a */
    public final /* synthetic */ FinderStreamMonitorView f226571a;

    public w(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226571a = finderStreamMonitorView;
    }

    @Override // f73.a
    public void a(int i16, int i17) {
        int i18 = FinderStreamMonitorView.B;
        FinderStreamMonitorView finderStreamMonitorView = this.f226571a;
        finderStreamMonitorView.g(i16).f226489c = kc.a();
        finderStreamMonitorView.g(i16).f226490d = i17;
    }

    @Override // f73.a
    public void b(int i16) {
        int i17 = FinderStreamMonitorView.B;
        this.f226571a.g(i16).f226488b = kc.a();
    }
}
