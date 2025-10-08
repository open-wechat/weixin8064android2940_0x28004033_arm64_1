package pj5;

import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import nj5.a1;
import nj5.b1;
import nj5.e1;
import nj5.z0;
import ph5.n0;

/* loaded from: classes14.dex */
public final class h implements g {

    /* renamed from: a */
    public final e1 f327830a;

    /* renamed from: b */
    public final b1 f327831b;

    public h(e1 strings, b1 qualifiedNames) {
        o.g(strings, "strings");
        o.g(qualifiedNames, "qualifiedNames");
        this.f327830a = strings;
        this.f327831b = qualifiedNames;
    }

    @Override // pj5.g
    public String a(int i16) {
        oh5.o oVarC = c(i16);
        List list = (List) oVarC.f319915d;
        String strE0 = n0.e0((List) oVarC.f319916e, ".", null, null, 0, null, null, 62, null);
        if (list.isEmpty()) {
            return strE0;
        }
        return n0.e0(list, "/", null, null, 0, null, null, 62, null) + '/' + strE0;
    }

    @Override // pj5.g
    public boolean b(int i16) {
        return ((Boolean) c(i16).f319917f).booleanValue();
    }

    public final oh5.o c(int i16) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z16 = false;
        while (i16 != -1) {
            a1 a1Var = (a1) this.f327831b.f311940e.get(i16);
            String str = (String) this.f327830a.f311988e.get(a1Var.f311924g);
            z0 z0Var = a1Var.f311925h;
            o.d(z0Var);
            int iOrdinal = z0Var.ordinal();
            if (iOrdinal == 0) {
                linkedList2.addFirst(str);
            } else if (iOrdinal == 1) {
                linkedList.addFirst(str);
            } else if (iOrdinal == 2) {
                linkedList2.addFirst(str);
                z16 = true;
            }
            i16 = a1Var.f311923f;
        }
        return new oh5.o(linkedList, linkedList2, Boolean.valueOf(z16));
    }

    @Override // pj5.g
    public String getString(int i16) {
        String str = (String) this.f327830a.f311988e.get(i16);
        o.f(str, "getString(...)");
        return str;
    }
}
