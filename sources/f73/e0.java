package f73;

import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;

/* loaded from: classes2.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderStreamMonitorView f226387d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f226388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(FinderStreamMonitorView finderStreamMonitorView, String str) {
        super(0);
        this.f226387d = finderStreamMonitorView;
        this.f226388e = str;
    }

    @Override // di5.a
    public Object invoke() {
        FinderStreamMonitorView finderStreamMonitorView = this.f226387d;
        finderStreamMonitorView.getGlobalPreloadTv().setText(this.f226388e);
        androidx.recyclerview.widget.c2 adapter = finderStreamMonitorView.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        finderStreamMonitorView.getGlobalPreloadTv().setOnClickListener(new d0(finderStreamMonitorView));
        return oh5.f0.f319900a;
    }
}
