package lt4;

import android.content.ContentValues;

/* loaded from: classes4.dex */
public final class c1 {

    /* renamed from: a */
    public final a1 f300457a;

    /* renamed from: b */
    public final ContentValues f300458b;

    /* renamed from: c */
    public i f300459c;

    public c1(a1 table, ContentValues values) {
        kotlin.jvm.internal.o.g(table, "table");
        kotlin.jvm.internal.o.g(values, "values");
        this.f300457a = table;
        this.f300458b = values;
    }

    public final d1 a() {
        a1 a1Var = this.f300457a;
        if (a1Var instanceof v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String strC = a1Var.c();
        i iVar = this.f300459c;
        String strC2 = iVar != null ? iVar.c() : null;
        i iVar2 = this.f300459c;
        return new d1(strC, this.f300458b, strC2, iVar2 != null ? iVar2.e() : null);
    }

    public final c1 b(i condition) {
        kotlin.jvm.internal.o.g(condition, "condition");
        this.f300459c = condition;
        return this;
    }
}
