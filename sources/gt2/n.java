package gt2;

import com.tencent.mm.sdk.platformtools.m2;
import ft2.p0;
import ft2.x0;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f255805a;

    /* renamed from: b, reason: collision with root package name */
    public volatile o f255806b;

    /* renamed from: c, reason: collision with root package name */
    public volatile q f255807c;

    /* renamed from: d, reason: collision with root package name */
    public volatile p f255808d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f255809e;

    /* renamed from: f, reason: collision with root package name */
    public e f255810f;

    public n(o oVar, q qVar, p pVar) {
        String str = "MicroMsg.MediaLoaderQueryController[" + hashCode() + ']';
        this.f255805a = str;
        m2.j(str, "init: ", null);
        this.f255806b = oVar;
        this.f255807c = qVar;
        this.f255808d = pVar;
    }

    public final void a() {
        m2.j(this.f255805a, "clear: ", null);
        this.f255809e = true;
        this.f255806b = null;
        this.f255807c = null;
        this.f255808d = null;
        e eVar = this.f255810f;
        if (eVar != null) {
            m2.j(eVar.f255753a, "clearCache: ", null);
            eVar.f255754b = false;
            ((LinkedHashMap) eVar.f255756d).clear();
            ((HashMap) eVar.f255757e).clear();
        }
    }

    public final void b(List result, boolean z16) {
        kotlin.jvm.internal.o.g(result, "result");
        if (this.f255806b != null) {
            if (!z16) {
                p0.m().c(new m(this, result));
                return;
            }
            x0 x0VarM = p0.m();
            x0VarM.a().postAtFrontOfQueue(new l(this, result));
        }
    }
}
