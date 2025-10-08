package ac1;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.shortlink.cgi.WxaShortLinkInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaShortLinkInfo f2314d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f2315e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f2316f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f2317g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f2318h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f2319i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f2320m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(WxaShortLinkInfo wxaShortLinkInfo, Activity activity, Activity activity2, di5.a aVar, m mVar, String str, di5.l lVar) {
        super(0);
        this.f2314d = wxaShortLinkInfo;
        this.f2315e = activity;
        this.f2316f = activity2;
        this.f2317g = aVar;
        this.f2318h = mVar;
        this.f2319i = str;
        this.f2320m = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        WxaShortLinkInfo wxaShortLinkInfo = this.f2314d;
        boolean zK0 = x8.K0(wxaShortLinkInfo.f83684i);
        Activity activity = this.f2315e;
        String string = zK0 ? activity.getString(R.string.f46267qy) : activity.getString(R.string.f46266qx, wxaShortLinkInfo.f83684i);
        kotlin.jvm.internal.o.d(string);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198335s = string;
        aVar.A = false;
        Activity activity2 = this.f2316f;
        aVar.f198338v = activity2.getString(R.string.f46264qv);
        aVar.f198339w = activity2.getString(R.string.f46265qw);
        aVar.E = new h(this.f2317g);
        aVar.F = new i(this.f2318h, activity, this.f2319i, this.f2320m);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(activity2, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return oh5.f0.f319900a;
    }
}
