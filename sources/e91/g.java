package e91;

import com.tencent.mm.plugin.appbrand.appcache.q7;
import com.tencent.mm.plugin.appbrand.appcache.s7;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.a35;
import wq4.b07;
import wq4.lv3;

/* loaded from: classes8.dex */
public class g implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lv3 f219851a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f219852b;

    public g(d dVar, lv3 lv3Var) {
        this.f219852b = dVar;
        this.f219851a = lv3Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        d dVar = this.f219852b;
        int i16 = dVar.E().f403485h.f395251d;
        a35 a35Var = this.f219851a.f404432g;
        Runnable runnable = dVar.f219843w;
        if (a35Var == null) {
            return null;
        }
        Object[] objArr = new Object[5];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(a35Var.f394416g);
        objArr[2] = Boolean.valueOf(a35Var.f394417h > 0);
        objArr[3] = Boolean.valueOf(a35Var.f394419m);
        objArr[4] = Boolean.valueOf(a35Var.f394413d);
        m2.j("MicroMsg.WxaCommLibVersionChecker", "updateByLaunchWxaApp, reqVersion:%d, respVersion:%d, force_update:%b, rely_update:%b, need_update:%b", objArr);
        g0.INSTANCE.y(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX, 21);
        b07 b07Var = new b07();
        b07Var.f395218d = a35Var.f394414e;
        b07Var.f395219e = a35Var.f394415f;
        b07Var.f395220f = a35Var.f394416g;
        b07Var.f395222h = a35Var.f394417h;
        b07Var.f395223i = (a35Var.f394413d || a35Var.f394419m) ? 1 : 0;
        b07Var.f395224m = a35Var.f394418i;
        q7.b(i16, b07Var, s7.Launch, runnable);
        return null;
    }
}
