package e65;

import java.util.Stack;

/* loaded from: classes8.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final a f219464a = new a();

    public static final void a(g gVar) {
        b bVarC = c();
        ((q) gVar.b(new t(bVarC))).p(new s(bVarC));
    }

    public static final b b() {
        ThreadLocal threadLocal = r.f219460b.f219461a;
        Stack stack = (Stack) threadLocal.get();
        d dVar = (stack == null || stack.size() == 0) ? null : (d) ((Stack) threadLocal.get()).peek();
        return dVar != null ? ((q) dVar).f219451r : f219464a;
    }

    public static final b c() {
        b bVarB = b();
        if (bVarB != null) {
            bVarB.b();
        } else {
            d65.b.c("Vending.QuickAccess", "dummy mario", new Object[0]);
        }
        return bVarB;
    }

    public static final d d() {
        q qVar = new q();
        qVar.y(new Object[0]);
        return qVar;
    }

    public static final d e(Object obj) {
        q qVar = new q();
        qVar.y(obj);
        return qVar;
    }

    public static final d f(Object obj, Object obj2) {
        q qVar = new q();
        qVar.y(obj, obj2);
        return qVar;
    }

    public static final d g(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        qVar.y(obj, obj2, obj3);
        return qVar;
    }

    public static final d h(Object obj, Object obj2, Object obj3, Object obj4) {
        q qVar = new q();
        qVar.y(obj, obj2, obj3, obj4);
        return qVar;
    }

    public static final d i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        q qVar = new q();
        qVar.y(obj, obj2, obj3, obj4, obj5);
        return qVar;
    }

    public static final void j(b bVar, Object... objArr) {
        if (bVar == null) {
            d65.b.c("Vending.QuickAccess", "dummy mario", new Object[0]);
        } else if (objArr.length > 0) {
            bVar.c(objArr);
        } else {
            bVar.resume();
        }
    }
}
