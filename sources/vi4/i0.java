package vi4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class i0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f382851d;

    public i0(m0 m0Var) {
        this.f382851d = m0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        o oVar;
        a0 a0Var = (a0) obj;
        m0 m0Var = this.f382851d;
        m2.j(m0Var.f382862e, "get liveTransTextRes", null);
        if (a0Var != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = a0Var.f382816a;
            Iterator it = arrayList2.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                str = m0Var.f382862e;
                if (!zHasNext) {
                    break;
                }
                z zVar = (z) it.next();
                if (x8.K0(zVar.f382931c) || x8.K0(zVar.f382929a)) {
                    m2.s(str, "node.transText == nil or hashCode == nil , node.orgText = " + zVar.f382930b, null);
                } else {
                    arrayList.add(ph5.c1.j(new oh5.l("transText", zVar.f382931c), new oh5.l("hashCode", zVar.f382929a)));
                }
                if (!x8.K0(zVar.f382931c) && !x8.K0(zVar.f382930b) && (oVar = m0Var.f382868n) != null) {
                    String str2 = zVar.f382930b;
                    kotlin.jvm.internal.o.d(str2);
                    String str3 = zVar.f382931c;
                    kotlin.jvm.internal.o.d(str3);
                    ((f1) oVar).f382841a.f171714g.put(str2, str3);
                }
            }
            String string = new lf0.e(arrayList).toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            m2.j(str, "jsonData is ".concat(string), null);
            if (!x8.K0(((z) arrayList2.get(0)).f382932d)) {
                m0Var.f382863f = String.valueOf(((z) arrayList2.get(0)).f382932d);
            }
            m0Var.e(string);
        }
    }
}
