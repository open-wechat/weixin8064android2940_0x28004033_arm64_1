package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import ph5.c1;

/* loaded from: classes12.dex */
public final class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237204d;

    /* renamed from: e */
    public final /* synthetic */ boolean f237205e;

    public k(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, boolean z16) {
        this.f237204d = wxaLiteAppWidgetAdapter;
        this.f237205e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qf5.n nVarI = qf5.n.i();
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237204d;
        int i16 = wxaLiteAppWidgetAdapter.f27495f;
        oh5.l lVar = new oh5.l("activityId", String.valueOf(wxaLiteAppWidgetAdapter.f27493d));
        boolean z16 = this.f237205e;
        nVarI.l(i16, "onBackPressed", c1.j(lVar, new oh5.l("animation", Boolean.valueOf(z16)), new oh5.l("popPage", Boolean.TRUE)), new j(wxaLiteAppWidgetAdapter, z16));
    }
}
