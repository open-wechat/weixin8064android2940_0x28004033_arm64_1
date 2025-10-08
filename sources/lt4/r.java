package lt4;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class r {

    /* renamed from: a */
    public final a1 f300508a;

    /* renamed from: b */
    public final String f300509b;

    /* renamed from: c */
    public List f300510c;

    public r(a1 table, String name) {
        kotlin.jvm.internal.o.g(table, "table");
        kotlin.jvm.internal.o.g(name, "name");
        this.f300508a = table;
        this.f300509b = name;
    }

    public final s a() {
        a1 a1Var = this.f300508a;
        if (!(a1Var instanceof i0)) {
            throw new IllegalArgumentException("Not support multi table index");
        }
        List list = this.f300510c;
        if (list != null) {
            boolean z16 = false;
            if (list != null && ((ArrayList) list).isEmpty()) {
                z16 = true;
            }
            if (!z16) {
                StringBuilder sb6 = new StringBuilder("CREATE ");
                sb6.append("");
                sb6.append("INDEX IF NOT EXISTS ");
                sb6.append(this.f300509b);
                sb6.append(" ON ");
                sb6.append(((i0) a1Var).f300486a);
                sb6.append('(');
                List list2 = this.f300510c;
                sb6.append(list2 != null ? ph5.n0.e0(list2, ",", null, null, 0, null, q.f300507d, 30, null) : null);
                sb6.append(')');
                return new s(sb6.toString());
            }
        }
        throw new IllegalArgumentException("empty columns");
    }

    public final r b(h... columns) {
        kotlin.jvm.internal.o.g(columns, "columns");
        ArrayList arrayList = new ArrayList(columns.length);
        for (h hVar : columns) {
            arrayList.add(hVar);
        }
        this.f300510c = arrayList;
        return this;
    }
}
