package f73;

import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes12.dex */
public final class j0 extends h42.d {

    /* renamed from: g */
    public final /* synthetic */ FinderStreamMonitorView f226437g;

    public j0(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226437g = finderStreamMonitorView;
    }

    @Override // h42.d
    public boolean l0() {
        return true;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        if (event instanceof h42.s) {
            int i16 = ((h42.s) event).f258965d;
            return i16 == 0 || i16 == 7 || i16 == 6;
        }
        if (!(event instanceof g42.f)) {
            return false;
        }
        int i17 = ((g42.f) event).f236016d;
        return i17 == 1 || i17 == 19 || i17 == 3 || i17 == 4 || i17 == 6 || i17 == 11 || i17 == 22 || i17 == 23;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        boolean z16 = ev5 instanceof h42.s;
        FinderStreamMonitorView finderStreamMonitorView = this.f226437g;
        if (z16) {
            ah0.v.V(new h0(finderStreamMonitorView, ev5));
        } else if (ev5 instanceof g42.f) {
            ah0.v.V(new i0(ev5, finderStreamMonitorView));
        }
    }
}
