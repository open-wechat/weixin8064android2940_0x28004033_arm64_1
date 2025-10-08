package ac1;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.shortlink.cgi.WxaShortLinkInfo;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f2280d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaShortLinkInfo f2281e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f2282f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f2283g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Activity f2284h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f2285i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f2286m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Activity activity, WxaShortLinkInfo wxaShortLinkInfo, di5.a aVar, m mVar, Activity activity2, String str, di5.l lVar) {
        super(0);
        this.f2280d = activity;
        this.f2281e = wxaShortLinkInfo;
        this.f2282f = aVar;
        this.f2283g = mVar;
        this.f2284h = activity2;
        this.f2285i = str;
        this.f2286m = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        Activity activity = this.f2280d;
        String string = activity.getString(R.string.f46266qx);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.f2281e.f83684i}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        aVar.f198335s = str;
        aVar.A = false;
        aVar.f198338v = activity.getString(R.string.f46264qv);
        aVar.f198339w = activity.getString(R.string.f46265qw);
        aVar.E = new c(this.f2282f);
        aVar.F = new d(this.f2283g, this.f2284h, this.f2285i, this.f2286m);
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(activity, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
        return oh5.f0.f319900a;
    }
}
