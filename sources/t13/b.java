package t13;

import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import da5.i;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Table f360232a;

    static {
        new a(null);
        oh5.g gVar = g.f360236a;
        Table table = ((Database) ((n) g.f360236a).getValue()).getTable("PayReceiptMsgRecord", i.f209656b);
        o.f(table, "getTable(...)");
        f360232a = table;
    }
}
