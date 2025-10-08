package vh4;

import com.tencent.mm.pluginsdk.model.app.u4;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;

/* loaded from: classes6.dex */
public final class f implements u4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f381830a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f381831b;

    public f(gj4.j jVar, y2 y2Var) {
        this.f381830a = jVar;
        this.f381831b = y2Var;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.u4
    public final void a(boolean z16, boolean z17) {
        m2.j("MicroMsg.WebSearch.LocalLaunchApplication", "onLaunchAppCallback(launchRet: %s, launchSuccess: %s)", Boolean.valueOf(z16), Boolean.valueOf(z17));
        y2 y2Var = this.f381831b;
        gj4.j jVar = this.f381830a;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, "localLaunchApplication:ok", null);
        } else {
            jVar.f247399d.c(y2Var.f247558c, "localLaunchApplication:fail", null);
        }
    }
}
