package y4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.g0;

/* loaded from: classes13.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final List f429446a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final List f429447b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final List f429448c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final List f429449d = new ArrayList();

    public u(kotlin.jvm.internal.i iVar) {
    }

    public final void a(long j16, long j17, List list, List list2) {
        List list3;
        int size = list2.size() - 1;
        List list4 = this.f429448c;
        if (size >= 0) {
            while (true) {
                int i16 = size - 1;
                t tVar = (t) list2.get(size);
                long j18 = tVar.f429444b;
                if (j18 > 0 && j18 < j16) {
                    list2.remove(size);
                } else if (tVar.f429443a < j17) {
                    ((ArrayList) list4).add(tVar);
                    if (kotlin.jvm.internal.o.b(list2, this.f429447b) && tVar.f429444b == -1) {
                        tVar.f429444b = System.nanoTime();
                    }
                }
                if (i16 < 0) {
                    break;
                } else {
                    size = i16;
                }
            }
        }
        if (((ArrayList) list4).size() > 0) {
            int size2 = ((ArrayList) list4).size();
            int i17 = 0;
            while (true) {
                list3 = this.f429449d;
                if (i17 >= size2) {
                    break;
                }
                if (!((ArrayList) list3).contains(Integer.valueOf(i17))) {
                    t tVar2 = (t) ((ArrayList) list4).get(i17);
                    int size3 = ((ArrayList) list4).size();
                    for (int i18 = i17 + 1; i18 < size3; i18++) {
                        t tVar3 = (t) ((ArrayList) list4).get(i18);
                        if (kotlin.jvm.internal.o.b(tVar2.f429445c.f429450a, tVar3.f429445c.f429450a)) {
                            if (tVar2.f429443a < tVar3.f429443a) {
                                ((ArrayList) list3).add(Integer.valueOf(i17));
                            } else {
                                ((ArrayList) list3).add(Integer.valueOf(i18));
                            }
                        }
                    }
                }
                i17++;
            }
            g0.s(list3);
            for (int size4 = ((ArrayList) list3).size() - 1; -1 < size4; size4--) {
                ((ArrayList) list4).remove(((Number) ((ArrayList) list3).get(size4)).intValue());
            }
            int size5 = ((ArrayList) list4).size();
            for (int i19 = 0; i19 < size5; i19++) {
                list.add(((t) ((ArrayList) list4).get(i19)).f429445c);
            }
            ((ArrayList) list4).clear();
            ((ArrayList) list3).clear();
        }
    }

    public final void b() {
        synchronized (this.f429447b) {
            int size = ((ArrayList) this.f429447b).size();
            while (true) {
                size--;
                if (-1 < size) {
                    if (((t) ((ArrayList) this.f429447b).get(size)).f429444b != -1) {
                        ((ArrayList) this.f429447b).remove(size);
                    }
                }
            }
        }
    }

    public final List c(long j16, long j17) {
        ArrayList arrayList;
        synchronized (this.f429447b) {
            arrayList = new ArrayList(((ArrayList) this.f429446a).size() + ((ArrayList) this.f429447b).size());
            a(j16, j17, arrayList, this.f429446a);
            a(j16, j17, arrayList, this.f429447b);
        }
        return arrayList;
    }

    public final void d(String str, List list, long j16) {
        synchronized (this.f429447b) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                t tVar = (t) it.next();
                if (kotlin.jvm.internal.o.b(tVar.f429445c.f429450a, str) && tVar.f429444b < 0) {
                    tVar.f429444b = j16;
                }
            }
        }
    }
}
