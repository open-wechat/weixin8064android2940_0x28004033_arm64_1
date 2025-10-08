package j1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes12.dex */
public final class i1 implements c4 {

    /* renamed from: a, reason: collision with root package name */
    public final Set f275634a;

    /* renamed from: b, reason: collision with root package name */
    public final List f275635b;

    /* renamed from: c, reason: collision with root package name */
    public final List f275636c;

    /* renamed from: d, reason: collision with root package name */
    public final List f275637d;

    public i1(Set abandoning) {
        kotlin.jvm.internal.o.g(abandoning, "abandoning");
        this.f275634a = abandoning;
        this.f275635b = new ArrayList();
        this.f275636c = new ArrayList();
        this.f275637d = new ArrayList();
    }

    public final void a() {
        Set set = this.f275634a;
        if (!set.isEmpty()) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                d4 d4Var = (d4) it.next();
                it.remove();
                d4Var.c();
            }
        }
    }

    public final void b() {
        List list = this.f275636c;
        boolean z16 = !list.isEmpty();
        Set set = this.f275634a;
        if (z16) {
            int size = ((ArrayList) list).size();
            while (true) {
                size--;
                if (-1 >= size) {
                    break;
                }
                d4 d4Var = (d4) ((ArrayList) list).get(size);
                if (!set.contains(d4Var)) {
                    d4Var.d();
                }
            }
        }
        List list2 = this.f275635b;
        if (!list2.isEmpty()) {
            ArrayList arrayList = (ArrayList) list2;
            int size2 = arrayList.size();
            for (int i16 = 0; i16 < size2; i16++) {
                d4 d4Var2 = (d4) arrayList.get(i16);
                set.remove(d4Var2);
                d4Var2.a();
            }
        }
    }

    public void c(d4 instance) {
        kotlin.jvm.internal.o.g(instance, "instance");
        List list = this.f275635b;
        int iLastIndexOf = ((ArrayList) list).lastIndexOf(instance);
        if (iLastIndexOf < 0) {
            ((ArrayList) this.f275636c).add(instance);
        } else {
            ((ArrayList) list).remove(iLastIndexOf);
            this.f275634a.remove(instance);
        }
    }

    public void d(d4 instance) {
        kotlin.jvm.internal.o.g(instance, "instance");
        List list = this.f275636c;
        int iLastIndexOf = ((ArrayList) list).lastIndexOf(instance);
        if (iLastIndexOf < 0) {
            ((ArrayList) this.f275635b).add(instance);
        } else {
            ((ArrayList) list).remove(iLastIndexOf);
            this.f275634a.remove(instance);
        }
    }
}
