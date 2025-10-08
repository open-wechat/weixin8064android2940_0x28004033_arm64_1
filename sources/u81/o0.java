package u81;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.q1;
import com.tencent.mm.sdk.platformtools.w9;

/* loaded from: classes8.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(c1 c1Var) {
        super(0);
        this.f371396d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        g gVar = this.f371396d.f371322g;
        if (gVar != null) {
            ((com.tencent.mm.plugin.appbrand.report.g1) gVar).da(7);
        }
        String url = "https://" + w9.a(R.string.fy9) + "/mp/readtemplate?t=weapp/airplay_intro_tmpl&appid=" + h.a(this.f371396d.f371316a).f70470m;
        if (((f) uc.f.a(f.class)) != null) {
            Context context = this.f371396d.f371316a.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            kotlin.jvm.internal.o.g(url, "url");
            q1 q1Var = (q1) uc.f.a(q1.class);
            if (q1Var != null) {
                q1Var.B(context, url, "", null);
            }
        }
        return oh5.f0.f319900a;
    }
}
