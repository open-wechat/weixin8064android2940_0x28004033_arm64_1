package lt4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class p extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f300503a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f300504b;

    /* renamed from: c, reason: collision with root package name */
    public final List f300505c;

    /* renamed from: d, reason: collision with root package name */
    public final List f300506d;

    public p(String column, boolean z16, List values) {
        kotlin.jvm.internal.o.g(column, "column");
        kotlin.jvm.internal.o.g(values, "values");
        this.f300503a = column;
        this.f300504b = z16;
        this.f300505c = values;
        ArrayList arrayList = new ArrayList(ph5.d0.q(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add("?");
        }
        this.f300506d = arrayList;
    }

    @Override // lt4.n
    public String c() {
        String strE0 = ph5.n0.e0(this.f300506d, ",", null, null, 0, null, null, 62, null);
        boolean z16 = this.f300504b;
        String str = this.f300503a;
        if (z16) {
            return str + " NOT IN (" + strE0 + ')';
        }
        return str + " IN (" + strE0 + ')';
    }

    @Override // lt4.n
    public String[] e() {
        return (String[]) this.f300505c.toArray(new String[0]);
    }
}
