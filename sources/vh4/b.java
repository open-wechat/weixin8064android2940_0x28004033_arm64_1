package vh4;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import mh4.i2;

/* loaded from: classes.dex */
public final class b extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f381816d = new b();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.FetchSearchConfigJsApi", "FetchSearchConfig invoked", null);
        i2.f(null, u51.p.CTRL_INDEX, 0L, null, true);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 506;
    }

    @Override // gj4.q2
    public String c() {
        return "fetchSearchConfig";
    }
}
