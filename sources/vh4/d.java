package vh4;

import bv4.n0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final d f381823d = new d();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("WebViewIsMinimizeTaskEnabledJSAPI", "addToStar: handleMsg", null);
        String str = msg.f247558c;
        String str2 = msg.f247564i + ":ok";
        HashMap map = new HashMap();
        map.put("data", Integer.valueOf(((p1) ((com.tencent.mm.plugin.multitask.l0) n0.c(com.tencent.mm.plugin.multitask.l0.class))).da() ? 1 : 0));
        map.put("multiContentSwitch", Integer.valueOf(((vt.i0) ((wt.e0) n0.c(wt.e0.class))).fa() ? 1 : 0));
        env.f247399d.c(str, str2, map);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "isMinimizeTaskEnabled";
    }
}
