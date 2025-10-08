package lt4;

import android.content.ContentValues;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class a1 implements n {
    public final r f(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        return new r(this, name);
    }

    public final d0 g(List columns) {
        kotlin.jvm.internal.o.g(columns, "columns");
        return new d0(this, columns);
    }

    public final d0 h(a column) {
        kotlin.jvm.internal.o.g(column, "column");
        return g(ph5.b0.c(column));
    }

    public final d0 i() {
        return new d0(this, ph5.p0.f327427d);
    }

    public final c1 j(ContentValues values) {
        kotlin.jvm.internal.o.g(values, "values");
        return new c1(this, values);
    }
}
