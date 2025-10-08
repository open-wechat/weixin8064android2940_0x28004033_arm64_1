package cz;

import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;

/* loaded from: classes9.dex */
public final class f {

    /* renamed from: a */
    public final Table f206927a;

    public f(Database db6) {
        kotlin.jvm.internal.o.g(db6, "db");
        op.a aVar = op.a.f321238b;
        db6.createTable("EcsWeShopExtItem", aVar);
        Table table = db6.getTable("EcsWeShopExtItem", aVar);
        kotlin.jvm.internal.o.f(table, "getTable(...)");
        this.f206927a = table;
    }
}
