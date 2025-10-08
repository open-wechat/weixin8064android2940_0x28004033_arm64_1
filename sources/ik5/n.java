package ik5;

import gk5.t0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.b1;

/* loaded from: classes14.dex */
public final class n {

    /* renamed from: a */
    public final Map f270743a;

    /* renamed from: b */
    public final jk5.w f270744b;

    /* renamed from: c */
    public final jk5.x f270745c;

    /* renamed from: d */
    public final /* synthetic */ x f270746d;

    public n(x xVar) {
        this.f270746d = xVar;
        List list = xVar.f270767h.f312232z;
        kotlin.jvm.internal.o.f(list, "getEnumEntryList(...)");
        int iC = b1.c(ph5.d0.q(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC < 16 ? 16 : iC);
        for (Object obj : list) {
            linkedHashMap.put(t0.b(xVar.f270774r.f248041b, ((nj5.c0) obj).f311952g), obj);
        }
        this.f270743a = linkedHashMap;
        x xVar2 = this.f270746d;
        this.f270744b = ((jk5.u) xVar2.f270774r.f248040a.f248008a).d(new l(this, xVar2));
        this.f270745c = ((jk5.u) this.f270746d.f270774r.f248040a.f248008a).b(new m(this));
    }
}
