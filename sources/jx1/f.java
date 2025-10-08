package jx1;

import android.text.TextUtils;
import h65.j;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a2;
import wq4.b2;
import wq4.m76;
import wq4.q96;

/* loaded from: classes14.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public e f284475a;

    public static void a(b2 b2Var, a2 a2Var, boolean z16) {
        if (a2Var == null) {
            return;
        }
        m76 m76Var = new m76();
        m76Var.f404744d = z16;
        m76Var.f404745e.addLast(a2Var);
        if (b2Var == null) {
            b2Var = new b2();
        }
        b2Var.f395254d.addLast(m76Var);
    }

    public static h65.b d(b2 b2Var, a2 a2Var) {
        if (b2Var != null) {
            LinkedList linkedList = b2Var.f395254d;
            if (!linkedList.isEmpty() && a2Var != null) {
                for (int size = linkedList.size() - 1; size >= 0; size--) {
                    m76 m76Var = (m76) linkedList.get(size);
                    if (m76Var != null) {
                        LinkedList linkedList2 = m76Var.f404745e;
                        if (linkedList2.isEmpty()) {
                            continue;
                        } else {
                            for (int size2 = linkedList2.size() - 1; size2 >= 0; size2--) {
                                a2 a2Var2 = (a2) linkedList2.get(size2);
                                if (a2Var2 != null && g.a(a2Var.f394362d, a2Var2.f394362d)) {
                                    return j.c(m76Var, Integer.valueOf(size));
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static a2 f(b2 b2Var) {
        if (b2Var == null) {
            return null;
        }
        LinkedList linkedList = b2Var.f395254d;
        m76 m76Var = !linkedList.isEmpty() ? (m76) linkedList.getLast() : null;
        if (m76Var == null) {
            return null;
        }
        LinkedList linkedList2 = m76Var.f404745e;
        if (linkedList2.isEmpty()) {
            return null;
        }
        return (a2) linkedList2.getLast();
    }

    public static void i(b2 b2Var, a2 a2Var) {
        boolean zIsEmpty = b2Var.f395254d.isEmpty();
        LinkedList linkedList = b2Var.f395254d;
        m76 m76Var = !zIsEmpty ? (m76) linkedList.getLast() : null;
        if (m76Var == null) {
            m76Var = new m76();
            linkedList.addLast(m76Var);
        }
        m76Var.f404745e.addLast(a2Var);
    }

    public static h65.b j(b2 b2Var, String str, int i16) {
        LinkedList linkedList;
        int size;
        if (!TextUtils.isEmpty(str) && b2Var != null && (size = (linkedList = b2Var.f395254d).size()) > 0) {
            int i17 = -1;
            int i18 = -1;
            for (int i19 = size - 1; i19 >= 0; i19--) {
                m76 m76Var = (m76) linkedList.get(i19);
                int size2 = m76Var.f404745e.size() - 1;
                while (true) {
                    if (size2 >= 0) {
                        q96 q96Var = ((a2) m76Var.f404745e.get(size2)).f394362d;
                        String str2 = q96Var.f408147d;
                        int i26 = q96Var.f408148e;
                        if (str.equals(str2)) {
                            i17 = i19;
                            i18 = size2;
                            break;
                        }
                        size2--;
                    }
                }
            }
            return i17 == -1 ? j.c(-1, -1) : j.c(Integer.valueOf(i17), Integer.valueOf(i18));
        }
        return j.c(-1, -1);
    }

    public h65.b b() {
        b2 b2VarA = b.a();
        return j.c(b2VarA, c(b2VarA));
    }

    public final a2 c(b2 b2Var) {
        if (b2Var == null) {
            return null;
        }
        LinkedList linkedList = b2Var.f395254d;
        m76 m76Var = !linkedList.isEmpty() ? (m76) linkedList.getLast() : null;
        if (m76Var == null) {
            return null;
        }
        LinkedList linkedList2 = m76Var.f404745e;
        if (linkedList2.isEmpty()) {
            return null;
        }
        return (a2) linkedList2.getLast();
    }

    public final boolean e(b2 b2Var) {
        if (b2Var == null) {
            return false;
        }
        LinkedList linkedList = b2Var.f395254d;
        m76 m76Var = !linkedList.isEmpty() ? (m76) linkedList.getLast() : null;
        return m76Var != null && m76Var.f404744d;
    }

    public final void g(b2 b2Var, int i16, a2 a2Var) {
        LinkedList linkedList;
        if (b2Var == null) {
            return;
        }
        LinkedList linkedList2 = b2Var.f395254d;
        m76 m76Var = (m76) linkedList2.getLast();
        int size = m76Var.f404745e.size();
        if (i16 < 0 || i16 >= size) {
            return;
        }
        while (true) {
            size--;
            linkedList = m76Var.f404745e;
            if (size < i16) {
                break;
            }
            a2 a2Var2 = (a2) linkedList.remove(size);
            e eVar = this.f284475a;
            if (eVar != null) {
                a2Var2.f394362d.f408149f = a2Var.f394362d.f408149f;
                ((ex1.c) eVar).a(a2Var2, a2Var);
            }
        }
        if (!linkedList.isEmpty() || linkedList2.isEmpty()) {
            return;
        }
        linkedList2.removeLast();
    }

    public final void h(b2 b2Var, int i16, a2 a2Var) {
        if (b2Var == null) {
            return;
        }
        LinkedList linkedList = b2Var.f395254d;
        int size = linkedList.size();
        if (i16 < 0 || i16 >= size) {
            return;
        }
        for (int i17 = size - 1; i17 >= i16; i17--) {
            Iterator it = ((m76) linkedList.remove(i17)).f404745e.iterator();
            while (it.hasNext()) {
                a2 a2Var2 = (a2) it.next();
                e eVar = this.f284475a;
                if (eVar != null) {
                    a2Var2.f394362d.f408149f = a2Var.f394362d.f408149f;
                    ((ex1.c) eVar).a(a2Var2, a2Var);
                }
            }
        }
    }
}
