package j5;

import android.database.sqlite.SQLiteStatement;

/* loaded from: classes11.dex */
public class i extends h implements i5.i {

    /* renamed from: e, reason: collision with root package name */
    public final SQLiteStatement f276869e;

    public i(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f276869e = sQLiteStatement;
    }

    public int a() {
        return this.f276869e.executeUpdateDelete();
    }
}
