package ik4;

import com.tencent.mm.repairer.config.search.RepairerConfigPreloadWebViewJsNotReady;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class f0 {

    /* renamed from: a */
    public static final f0 f270625a = new f0();

    /* renamed from: b */
    public static final HashMap f270626b = new HashMap();

    public final g0 a(int i16) {
        return (g0) f270626b.get(Integer.valueOf(i16));
    }

    public final g0 b(int i16) {
        g0 g0VarA = a(i16);
        if (g0VarA == null) {
            return null;
        }
        int iC = qy1.d.g().c(new RepairerConfigPreloadWebViewJsNotReady());
        HashMap map = f270626b;
        if (iC != 0) {
            map.remove(Integer.valueOf(i16));
            return g0VarA;
        }
        if (!g0VarA.f270636g.get()) {
            return null;
        }
        map.remove(Integer.valueOf(i16));
        return g0VarA;
    }

    public final void c(String url, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "preloadWebView url:" + url + " reset:" + z16 + " preloadScene:" + i16, null);
        if (z16) {
            ah0.v.V(new c0(i16));
        }
        ah0.v.V(new e0(url, i16));
    }
}
