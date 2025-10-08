package mh4;

import com.tencent.mm.pluginsdk.model.t3;
import java.util.HashMap;
import vj.l9;
import xb0.r3;

/* loaded from: classes6.dex */
public class p2 {

    /* renamed from: b */
    public static volatile p2 f305264b;

    /* renamed from: a */
    public final HashMap f305265a = new HashMap();

    public static p2 a() {
        if (f305264b == null) {
            synchronized (p2.class) {
                if (f305264b == null) {
                    f305264b = new p2();
                }
            }
        }
        return f305264b;
    }

    public void b(String str, boolean z16, int i16) {
        if (t3.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchPreloadExport", "disable tools and mp", null);
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchPreloadExport", "preload webSearch webView in MM preloadScene:%d", Integer.valueOf(i16));
                ((r3) ((yb0.b3) bv4.n0.c(yb0.b3.class))).getClass();
                ((vi4.v0) ((l9) bv4.n0.c(l9.class))).getClass();
                ik4.f0.f270625a.c(str, z16, i16);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchPreloadExport", "preloadWebView %s %s %s %s", com.tencent.mm.app.z.f51272c, str, 4, Boolean.valueOf(z16));
        if (!com.tencent.mm.sdk.platformtools.a3.v()) {
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                ((rd5.t0) rd5.t0.f344539d).g(new o2(this, str, 4, z16));
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchPreloadExport", "current preload mgr size %s", Integer.valueOf(this.f305265a.size()));
        if (z16) {
            this.f305265a.remove(4);
        }
        if (this.f305265a.containsKey(4)) {
            ((x2) this.f305265a.get(4)).a(str);
            return;
        }
        x2 x2Var = new x2(4);
        x2Var.a(str);
        this.f305265a.put(4, x2Var);
    }
}
