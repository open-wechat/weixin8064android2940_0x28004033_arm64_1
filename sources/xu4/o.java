package xu4;

import com.tencent.wcdb.database.SQLiteDatabase;

/* loaded from: classes10.dex */
public final class o {

    /* renamed from: a */
    public SQLiteDatabase f427834a;

    /* renamed from: b */
    public int f427835b;

    /* renamed from: c */
    public String f427836c;

    /* renamed from: d */
    public long f427837d;

    public void a(SQLiteDatabase sQLiteDatabase, int i16, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            this.f427834a = sQLiteDatabase;
            this.f427835b = i16;
            this.f427836c = str;
            this.f427837d = jCurrentTimeMillis;
        }
    }
}
