package xu4;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.CursorIndexOutOfBoundsException;
import com.tencent.wcdb.CursorWrapper;
import com.tencent.wcdb.database.SQLiteCursor;
import com.tencent.wcdb.database.SQLiteDirectCursor;

/* loaded from: classes10.dex */
public class q extends CursorWrapper {

    /* renamed from: d, reason: collision with root package name */
    public final int f427839d;

    /* renamed from: e, reason: collision with root package name */
    public final long f427840e;

    public q(Cursor cursor, String str) {
        super(cursor);
        if (cursor instanceof SQLiteDirectCursor) {
            this.f427839d = 2;
        } else if (cursor instanceof SQLiteCursor) {
            this.f427839d = 1;
        } else {
            this.f427839d = -1;
        }
        this.f427840e = System.nanoTime();
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mCursor.close();
        long jNanoTime = (System.nanoTime() - this.f427840e) / 1000;
        int i16 = this.f427839d;
        int i17 = i16 == 1 ? 0 : i16 == 2 ? 3 : -1;
        if (i17 >= 0) {
            f.f427810s.b(i17 + 1, i17 + 2, jNanoTime);
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public byte[] getBlob(int i16) {
        try {
            return super.getBlob(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getCount() {
        if (this.f427839d == 2) {
            StringBuilder sb6 = new StringBuilder("Slow operation: ");
            Throwable th6 = new Throwable();
            boolean z16 = x8.f182599a;
            sb6.append(c4.c(th6));
            m2.s("MicroMsg.MMDataBase", sb6.toString(), null);
        }
        try {
            return this.mCursor.getCount();
        } catch (IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return 0;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public double getDouble(int i16) {
        try {
            return super.getDouble(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return 0.0d;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public float getFloat(int i16) {
        try {
            return super.getFloat(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return 0.0f;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public int getInt(int i16) {
        try {
            return super.getInt(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return 0;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public long getLong(int i16) {
        try {
            return super.getLong(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return 0L;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public short getShort(int i16) {
        try {
            return super.getShort(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return (short) 0;
        }
    }

    @Override // com.tencent.wcdb.CursorWrapper, com.tencent.wcdb.Cursor, android.database.Cursor
    public String getString(int i16) {
        try {
            return super.getString(i16);
        } catch (CursorIndexOutOfBoundsException | IllegalStateException e16) {
            m2.n("MicroMsg.MMDataBase", e16, "", new Object[0]);
            return null;
        }
    }
}
