package su2;

import com.tencent.wcdb.database.SQLiteStatement;
import java.util.concurrent.atomic.AtomicBoolean;
import xu4.a0;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a */
    public final AtomicBoolean f359025a = new AtomicBoolean(false);

    /* renamed from: b */
    public final a0 f359026b;

    /* renamed from: c */
    public volatile SQLiteStatement f359027c;

    public d(a0 a0Var) {
        this.f359026b = a0Var;
    }

    public abstract String a();
}
