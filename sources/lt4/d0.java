package lt4;

import java.util.List;

/* loaded from: classes4.dex */
public final class d0 {

    /* renamed from: a */
    public final a1 f300462a;

    /* renamed from: b */
    public final List f300463b;

    /* renamed from: c */
    public String f300464c;

    /* renamed from: d */
    public i f300465d;

    /* renamed from: e */
    public e0 f300466e;

    /* renamed from: f */
    public List f300467f;

    /* renamed from: g */
    public List f300468g;

    /* renamed from: h */
    public long f300469h;

    /* renamed from: i */
    public boolean f300470i;

    public d0(a1 table, List columns) {
        kotlin.jvm.internal.o.g(table, "table");
        kotlin.jvm.internal.o.g(columns, "columns");
        this.f300462a = table;
        this.f300463b = columns;
        this.f300469h = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final lt4.g0 a() {
        /*
            Method dump skipped, instructions count: 347
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lt4.d0.a():lt4.g0");
    }

    public final d0 b(List groupByColumns) {
        kotlin.jvm.internal.o.g(groupByColumns, "groupByColumns");
        this.f300468g = groupByColumns;
        return this;
    }

    public final d0 c(int i16, int i17) {
        this.f300466e = new e0(i16, i17);
        return this;
    }

    public final d0 d(List orders) {
        kotlin.jvm.internal.o.g(orders, "orders");
        this.f300467f = orders;
        return this;
    }

    public final d0 e(o order) {
        kotlin.jvm.internal.o.g(order, "order");
        this.f300467f = ph5.b0.c(order);
        return this;
    }
}
