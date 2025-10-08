package j5;

import android.database.sqlite.SQLiteProgram;

/* loaded from: classes11.dex */
public class h implements i5.g {

    /* renamed from: d, reason: collision with root package name */
    public final SQLiteProgram f276868d;

    public h(SQLiteProgram sQLiteProgram) {
        this.f276868d = sQLiteProgram;
    }

    @Override // i5.g
    public void bindBlob(int i16, byte[] bArr) {
        this.f276868d.bindBlob(i16, bArr);
    }

    @Override // i5.g
    public void bindDouble(int i16, double d16) {
        this.f276868d.bindDouble(i16, d16);
    }

    @Override // i5.g
    public void bindLong(int i16, long j16) {
        this.f276868d.bindLong(i16, j16);
    }

    @Override // i5.g
    public void bindNull(int i16) {
        this.f276868d.bindNull(i16);
    }

    @Override // i5.g
    public void bindString(int i16, String str) {
        this.f276868d.bindString(i16, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f276868d.close();
    }
}
