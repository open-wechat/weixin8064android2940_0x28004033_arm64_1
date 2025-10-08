package et2;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import wq4.c2;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final f f223843d = new f();

    public f() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        c2 c2Var;
        Set setEntrySet = n.f223851e.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        do {
            c2Var = null;
            if (!it.hasNext()) {
                break;
            }
            x xVar = (x) ((Map.Entry) it.next()).getValue();
            if (xVar != null) {
                tt2.b bVar = xVar.f223898u;
                dt2.m mVar = bVar instanceof dt2.m ? (dt2.m) bVar : null;
                if (mVar != null) {
                    if (!mVar.isShowing()) {
                        mVar = null;
                    }
                    if (mVar != null) {
                        c2Var = mVar.f215990l;
                    }
                }
            }
        } while (c2Var == null);
        return c2Var;
    }
}
