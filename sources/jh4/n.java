package jh4;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.x2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class n implements gj4.e {

    /* renamed from: a */
    public final /* synthetic */ q f280089a;

    /* renamed from: b */
    public final /* synthetic */ String f280090b;

    public n(q qVar, String str) {
        this.f280089a = qVar;
        this.f280090b = str;
    }

    @Override // gj4.e
    public final void c(String str, String str2, Map map) {
        HashMap map2 = new HashMap();
        kotlin.jvm.internal.o.d(str2);
        map2.put("err_msg", str2);
        if (map != null) {
            map2.putAll(map);
        }
        String strA = x2.a(str, map2, false, "");
        q qVar = this.f280089a;
        m2.j(qVar.f280077c, "invoke callback: " + str2 + ", " + this.f280090b + ", " + strA, null);
        c cVar = (c) qVar.f280076b;
        String str3 = this.f280090b;
        String string = new lf0.g(strA).a("__params").toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        c.v(cVar, str3, string, null, 4, null);
    }
}
