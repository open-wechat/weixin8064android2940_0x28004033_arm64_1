package t13;

import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Table;
import da5.k;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a */
    public static final Table f360233a;

    static {
        new c(null);
        oh5.g gVar = g.f360236a;
        Table table = ((Database) ((n) g.f360236a).getValue()).getTable("WalletLuckyMoneyExtraInfo", k.f209666b);
        o.f(table, "getTable(...)");
        f360233a = table;
    }
}
