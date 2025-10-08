package lt4;

import android.content.ContentValues;

/* loaded from: classes4.dex */
public final class d1 extends z0 {

    /* renamed from: c, reason: collision with root package name */
    public final String f300471c;

    /* renamed from: d, reason: collision with root package name */
    public final ContentValues f300472d;

    /* renamed from: e, reason: collision with root package name */
    public final String f300473e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(String table, ContentValues values, String str, String[] strArr) {
        super("", strArr);
        kotlin.jvm.internal.o.g(table, "table");
        kotlin.jvm.internal.o.g(values, "values");
        this.f300471c = table;
        this.f300472d = values;
        this.f300473e = str;
    }

    public final int f(ht4.i0 i0Var) {
        if (i0Var != null) {
            return i0Var.e(this.f300471c, this.f300472d, this.f300473e, this.f300525b);
        }
        return -1;
    }
}
