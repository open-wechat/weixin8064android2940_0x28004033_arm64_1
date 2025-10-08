package ve;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public List f381202a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f381203b = oh5.h.a(new l(this));

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f381204c = oh5.h.a(new k(this));

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f381205d = oh5.h.a(new j(this));

    public String toString() {
        StringBuilder sb6 = new StringBuilder("(virtual memory size=");
        n nVar = s.f381206c;
        sb6.append(nVar.a(((Number) ((oh5.n) this.f381203b).getValue()).intValue() * 1024));
        sb6.append(", rss=");
        sb6.append(nVar.a(((Number) ((oh5.n) this.f381204c).getValue()).intValue() * 1024));
        sb6.append(", pss=");
        sb6.append(nVar.a(((Number) ((oh5.n) this.f381205d).getValue()).intValue() * 1024));
        sb6.append(", count=");
        List list = this.f381202a;
        kotlin.jvm.internal.o.d(list);
        sb6.append(list.size());
        sb6.append(')');
        String str = sb6.toString() + "\nTop:\n";
        List list2 = this.f381202a;
        kotlin.jvm.internal.o.d(list2);
        List list3 = this.f381202a;
        kotlin.jvm.internal.o.d(list3);
        Iterator it = list2.subList(0, Math.min(50, list3.size())).iterator();
        while (it.hasNext()) {
            str = str + "* " + ((i) it.next()) + '\n';
        }
        return str;
    }
}
