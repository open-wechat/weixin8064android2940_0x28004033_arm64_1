package ab3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.r;
import ph5.n0;
import wq4.h05;
import wq4.i05;
import wq4.j05;
import wq4.zl5;
import zk5.k0;

/* loaded from: classes4.dex */
public final class g extends qb3.a {

    /* renamed from: d */
    public final j05 f2153d;

    /* renamed from: e */
    public String f2154e;

    /* renamed from: f */
    public final HashSet f2155f;

    public g(j05 previewItemObj) {
        o.g(previewItemObj, "previewItemObj");
        this.f2153d = previewItemObj;
        this.f2155f = new HashSet();
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        i05 i05Var;
        o.g(scope, "scope");
        o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        j05 j05Var = this.f2153d;
        LinkedList sourceList = j05Var.f402010d;
        o.f(sourceList, "sourceList");
        Iterator it = sourceList.iterator();
        while (true) {
            if (!it.hasNext()) {
                LinkedList sourceList2 = j05Var.f402010d;
                o.f(sourceList2, "sourceList");
                i05Var = (i05) n0.X(sourceList2);
                break;
            }
            i05Var = (i05) it.next();
            if (o.b(i05Var.f401222e, this.f2154e)) {
                break;
            }
        }
        if (i05Var != null) {
            LinkedList linkedList = i05Var.f401221d;
            int size = linkedList.size();
            for (int i16 = 0; i16 < size; i16++) {
                h05 h05Var = (h05) linkedList.get(i16);
                String str = h05Var.f400444d;
                if (str != null) {
                    boolean zContains = this.f2155f.contains(i05Var.f401222e + '-' + str);
                    ArrayList arrayList = dVar.f335204c;
                    String str2 = i05Var.f401222e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    j jVar = new j(str, i16, h05Var, str2);
                    jVar.f2165h = zContains;
                    arrayList.add(jVar);
                }
            }
        }
        k0Var.g(dVar);
        return new r(k0Var);
    }

    @Override // qb3.f
    public void onCreate() {
        LinkedList<zl5> selectItemList = this.f2153d.f402011e;
        o.f(selectItemList, "selectItemList");
        for (zl5 zl5Var : selectItemList) {
            h05 h05Var = zl5Var.f416171d;
            if (h05Var != null) {
                this.f2155f.add(zl5Var.f416172e + '-' + h05Var.f400444d);
            }
        }
    }
}
