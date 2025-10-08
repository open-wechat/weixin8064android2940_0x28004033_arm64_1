package t1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes12.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ r0 f360170d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var) {
        super(2);
        this.f360170d = r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int i16;
        Set applied = (Set) obj;
        kotlin.jvm.internal.o.g(applied, "applied");
        kotlin.jvm.internal.o.g((m) obj2, "<anonymous parameter 1>");
        r0 r0Var = this.f360170d;
        synchronized (r0Var.f360186d) {
            k1.i iVar = r0Var.f360186d;
            int i17 = iVar.f285542f;
            i16 = 0;
            if (i17 > 0) {
                Object[] objArr = iVar.f285540d;
                int i18 = 0;
                do {
                    n0 n0Var = (n0) objArr[i16];
                    HashSet hashSet = n0Var.f360166c;
                    k1.e eVar = n0Var.f360165b;
                    Iterator it = applied.iterator();
                    while (it.hasNext()) {
                        int iB = eVar.b(it.next());
                        if (iB >= 0) {
                            Iterator it5 = eVar.d(iB).iterator();
                            while (true) {
                                k1.c cVar = (k1.c) it5;
                                if (cVar.hasNext()) {
                                    hashSet.add(cVar.next());
                                    i18 = 1;
                                }
                            }
                        }
                    }
                    i16++;
                } while (i16 < i17);
                i16 = i18;
            }
        }
        if (i16 != 0) {
            r0 r0Var2 = this.f360170d;
            r0Var2.f360183a.invoke(new o0(r0Var2));
        }
        return oh5.f0.f319900a;
    }
}
