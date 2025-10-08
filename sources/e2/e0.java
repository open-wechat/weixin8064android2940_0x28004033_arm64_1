package e2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class e0 extends j1.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(d0 root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
    }

    @Override // j1.e
    public void b(int i16, int i17) {
        k((d0) this.f275528c).e(i16, i17);
    }

    @Override // j1.e
    public void e(int i16, int i17, int i18) {
        b bVarK = k((d0) this.f275528c);
        List list = bVarK.f217743c;
        int i19 = 0;
        if (i16 > i17) {
            while (i19 < i18) {
                ArrayList arrayList = (ArrayList) list;
                d0 d0Var = (d0) arrayList.get(i16);
                arrayList.remove(i16);
                arrayList.add(i17, d0Var);
                i17++;
                i19++;
            }
        } else {
            while (i19 < i18) {
                ArrayList arrayList2 = (ArrayList) list;
                d0 d0Var2 = (d0) arrayList2.get(i16);
                arrayList2.remove(i16);
                arrayList2.add(i17 - 1, d0Var2);
                i19++;
            }
        }
        bVarK.c();
    }

    @Override // j1.e
    public void f(int i16, Object obj) {
        d0 instance = (d0) obj;
        kotlin.jvm.internal.o.g(instance, "instance");
        b bVarK = k((d0) this.f275528c);
        bVarK.getClass();
        List list = bVarK.f217743c;
        if (i16 < ((ArrayList) list).size()) {
            ((ArrayList) list).set(i16, instance);
        } else {
            ((ArrayList) list).add(instance);
        }
        instance.d(bVarK.f217748h);
        bVarK.c();
    }

    @Override // j1.e
    public void g(int i16, Object obj) {
        d0 instance = (d0) obj;
        kotlin.jvm.internal.o.g(instance, "instance");
    }

    @Override // j1.a
    public void j() {
        b bVarK = k((d0) this.f275526a);
        bVarK.e(0, ((ArrayList) bVarK.f217743c).size());
    }

    public final b k(d0 d0Var) {
        if (d0Var instanceof b) {
            return (b) d0Var;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group".toString());
    }
}
