package su2;

import com.tencent.wcdb.database.SQLiteStatement;
import java.util.Iterator;

/* loaded from: classes10.dex */
public abstract class a extends d {
    public abstract void b(SQLiteStatement sQLiteStatement, Object obj);

    public final void c(Iterable iterable) {
        SQLiteStatement sQLiteStatementCompileStatement;
        if (this.f359025a.compareAndSet(false, true)) {
            if (this.f359027c == null) {
                this.f359027c = this.f359026b.r().compileStatement(a());
            }
            sQLiteStatementCompileStatement = this.f359027c;
        } else {
            sQLiteStatementCompileStatement = this.f359026b.r().compileStatement(a());
        }
        try {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                b(sQLiteStatementCompileStatement, it.next());
                sQLiteStatementCompileStatement.executeInsert();
            }
        } finally {
            if (sQLiteStatementCompileStatement == this.f359027c) {
                this.f359025a.set(false);
            }
        }
    }

    public final void d(Object obj) {
        SQLiteStatement sQLiteStatementCompileStatement;
        if (this.f359025a.compareAndSet(false, true)) {
            if (this.f359027c == null) {
                this.f359027c = this.f359026b.r().compileStatement(a());
            }
            sQLiteStatementCompileStatement = this.f359027c;
        } else {
            sQLiteStatementCompileStatement = this.f359026b.r().compileStatement(a());
        }
        try {
            b(sQLiteStatementCompileStatement, obj);
            sQLiteStatementCompileStatement.executeInsert();
        } finally {
            if (sQLiteStatementCompileStatement == this.f359027c) {
                this.f359025a.set(false);
            }
        }
    }
}
