package nq0;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.n0;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final List f313311a;

    /* renamed from: b, reason: collision with root package name */
    public final List f313312b;

    /* renamed from: c, reason: collision with root package name */
    public final List f313313c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumSet f313314d;

    /* renamed from: e, reason: collision with root package name */
    public final e f313315e;

    /* renamed from: f, reason: collision with root package name */
    public final Set f313316f;

    /* renamed from: g, reason: collision with root package name */
    public final Set f313317g;

    /* renamed from: h, reason: collision with root package name */
    public final Set f313318h;

    public c(List inserts, List deletes, List updates, EnumSet options, e eVar) {
        o.g(inserts, "inserts");
        o.g(deletes, "deletes");
        o.g(updates, "updates");
        o.g(options, "options");
        this.f313311a = inserts;
        this.f313312b = deletes;
        this.f313313c = updates;
        this.f313314d = options;
        this.f313315e = eVar;
        ArrayList arrayList = new ArrayList(d0.q(inserts, 10));
        Iterator it = inserts.iterator();
        while (it.hasNext()) {
            arrayList.add(((b) it.next()).f313308a);
        }
        this.f313316f = n0.V0(arrayList);
        List list = this.f313312b;
        ArrayList arrayList2 = new ArrayList(d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            arrayList2.add(((b) it5.next()).f313308a);
        }
        this.f313317g = n0.V0(arrayList2);
        List list2 = this.f313313c;
        ArrayList arrayList3 = new ArrayList(d0.q(list2, 10));
        Iterator it6 = list2.iterator();
        while (it6.hasNext()) {
            arrayList3.add(((b) it6.next()).f313308a);
        }
        this.f313318h = n0.V0(arrayList3);
    }

    public final boolean a() {
        return (this.f313311a.size() + this.f313312b.size()) + this.f313313c.size() > 0;
    }

    public String toString() {
        StringBuilder sb6;
        StringBuilder sb7;
        StringBuilder sb8;
        List list = this.f313311a;
        if (list.isEmpty()) {
            sb6 = new StringBuilder();
            sb6.append(list.size());
            sb6.append(" inserts");
        } else {
            sb6 = new StringBuilder();
            sb6.append(list.size());
            sb6.append(" inserts\n");
            sb6.append(list);
        }
        String string = sb6.toString();
        List list2 = this.f313312b;
        if (list2.isEmpty()) {
            sb7 = new StringBuilder();
            sb7.append(list2.size());
            sb7.append(" deletes");
        } else {
            sb7 = new StringBuilder();
            sb7.append(list2.size());
            sb7.append(" deletes\n");
            sb7.append(list2);
        }
        String string2 = sb7.toString();
        List list3 = this.f313313c;
        if (list3.isEmpty()) {
            sb8 = new StringBuilder();
            sb8.append(list3.size());
            sb8.append(" updates");
        } else {
            sb8 = new StringBuilder();
            sb8.append(list3.size());
            sb8.append(" updates\n");
            sb8.append(list3);
        }
        return "TimelineMutationInfo " + super.toString() + "; \n" + string + " \n" + string2 + " \n" + sb8.toString() + '>';
    }
}
