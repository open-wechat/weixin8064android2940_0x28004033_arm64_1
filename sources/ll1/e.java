package ll1;

import com.tencent.mm.network.h2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import fl1.o;
import java.util.HashMap;
import ph5.b0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class e extends jl1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f298682a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f298683b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f298684c;

    public e(String str, String str2, o oVar) {
        this.f298682a = str;
        this.f298683b = str2;
        this.f298684c = oVar;
    }

    @Override // jl1.b
    public boolean b(Object obj, int i16, HashMap headers) {
        h2 connection = (h2) obj;
        kotlin.jvm.internal.o.g(connection, "connection");
        kotlin.jvm.internal.o.g(headers, "headers");
        com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.c(headers, "fetchRes");
        if (i16 != 200) {
            return false;
        }
        o oVar = this.f298684c;
        oVar.l().putAll(headers);
        oVar.l().put("status", b0.c(String.valueOf(i16)));
        a2 a2VarF = p2.f(headers);
        if (a2VarF == a2.f88821m) {
            a2VarF = a2.f88816e;
        }
        oVar.z(a2VarF, this.f298682a);
        return true;
    }

    @Override // jl1.b
    public void c(Object obj) {
        h2 connection = (h2) obj;
        kotlin.jvm.internal.o.g(connection, "connection");
        String str = this.f298682a;
        if (str.length() > 0) {
            String str2 = this.f298683b;
            if (str2.length() > 0) {
                connection.e(oa.b.ORIGIN, i0.w(str2, "https", false) ? "https://".concat(str) : "http://".concat(str));
                connection.e("referer", str2);
            }
        }
    }
}
