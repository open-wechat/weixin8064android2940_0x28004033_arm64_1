package l42;

import androidx.lifecycle.c1;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import d05.u;
import dz0.w6;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import kotlin.jvm.internal.o;
import pp2.z8;
import to2.l0;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class j implements d {

    /* renamed from: a */
    public final z8 f295695a;

    /* renamed from: b */
    public final l0 f295696b;

    public j(z8 manager) {
        o.g(manager, "manager");
        this.f295695a = manager;
        c1 c1VarA = u.f207372a.e(w6.class).a(l0.class);
        o.f(c1VarA, "get(...)");
        this.f295696b = (l0) c1VarA;
    }

    public static void b(j jVar, lk2 lk2Var, String str, int i16, Object obj) {
        Object objPrevious;
        kr2 kr2VarP0;
        if ((i16 & 2) != 0) {
            str = k12.b.f285577e.m0();
        }
        jVar.getClass();
        if (lk2Var.f404135e == 15) {
            HashSet hashSet = new HashSet();
            Iterator it = lk2Var.f404137g.iterator();
            while (it.hasNext()) {
                String str2 = ((kr2) it.next()).f403377i;
                if (str2 == null) {
                    str2 = "";
                }
                hashSet.add(str2);
            }
            LinkedList linkedListE = ((w6) n0.c(w6.class)).ke().e(15, str);
            synchronized (linkedListE) {
                ListIterator listIterator = linkedListE.listIterator(linkedListE.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (o.b(str, ((ra) objPrevious).field_username)) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
            }
            ra raVar = (ra) objPrevious;
            if (raVar != null) {
                for (String str3 : raVar.Q0()) {
                    if (!hashSet.contains(str3) && (kr2VarP0 = raVar.P0(str3)) != null) {
                        lk2Var.f404137g.add(kr2VarP0);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:743:0x06cd  */
    /* JADX WARN: Removed duplicated region for block: B:754:0x0710 A[PHI: r7 r13 r15 r22
  0x0710: PHI (r7v16 long) = (r7v6 long), (r7v6 long), (r7v10 long), (r7v18 long) binds: [B:750:0x06e1, B:752:0x06e9, B:742:0x06c9, B:678:0x054d] A[DONT_GENERATE, DONT_INLINE]
  0x0710: PHI (r13v37 java.lang.String) = (r13v1 java.lang.String), (r13v1 java.lang.String), (r13v3 java.lang.String), (r13v38 java.lang.String) binds: [B:750:0x06e1, B:752:0x06e9, B:742:0x06c9, B:678:0x054d] A[DONT_GENERATE, DONT_INLINE]
  0x0710: PHI (r15v29 int) = (r15v1 int), (r15v1 int), (r15v3 int), (r15v30 int) binds: [B:750:0x06e1, B:752:0x06e9, B:742:0x06c9, B:678:0x054d] A[DONT_GENERATE, DONT_INLINE]
  0x0710: PHI (r22v14 java.lang.String) = (r22v1 java.lang.String), (r22v1 java.lang.String), (r22v3 java.lang.String), (r22v15 java.lang.String) binds: [B:750:0x06e1, B:752:0x06e9, B:742:0x06c9, B:678:0x054d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:757:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x0757  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x075e  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x078d  */
    /* JADX WARN: Removed duplicated region for block: B:769:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:810:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:833:0x0929  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x09c8  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x0a83  */
    /* JADX WARN: Removed duplicated region for block: B:885:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:891:0x0aa6  */
    /* JADX WARN: Removed duplicated region for block: B:894:0x0ab1  */
    /* JADX WARN: Removed duplicated region for block: B:895:0x0ab3  */
    /* JADX WARN: Removed duplicated region for block: B:903:0x0af3  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x0af8  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x0b0b  */
    /* JADX WARN: Removed duplicated region for block: B:912:0x0b0e  */
    /* JADX WARN: Removed duplicated region for block: B:913:0x0b10  */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.lang.Object] */
    @Override // l42.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.finder.extension.reddot.ra a(l42.c r49) {
        /*
            Method dump skipped, instructions count: 2880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l42.j.a(l42.c):com.tencent.mm.plugin.finder.extension.reddot.ra");
    }
}
