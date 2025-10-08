package bn3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.o9;
import gj4.y2;

/* loaded from: classes.dex */
public final class j extends cn3.c {

    /* renamed from: e */
    public static final j f17133e = new j();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Context context = env.f247396a;
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return o9.NAME;
    }
}
