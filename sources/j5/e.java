package j5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import e5.t;

/* loaded from: classes11.dex */
public class e extends SQLiteOpenHelper {

    /* renamed from: d */
    public final c[] f276858d;

    /* renamed from: e */
    public final i5.c f276859e;

    /* renamed from: f */
    public boolean f276860f;

    public e(Context context, String str, c[] cVarArr, i5.c cVar) {
        super(context, str, null, cVar.f266964a, new d(cVar, cVarArr));
        this.f276859e = cVar;
        this.f276858d = cVarArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public j5.c a(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r3 = this;
            j5.c[] r0 = r3.f276858d
            r1 = 0
            r2 = r0[r1]
            if (r2 == 0) goto L10
            android.database.sqlite.SQLiteDatabase r2 = r2.f276855d
            if (r2 != r4) goto Ld
            r2 = 1
            goto Le
        Ld:
            r2 = r1
        Le:
            if (r2 != 0) goto L17
        L10:
            j5.c r2 = new j5.c
            r2.<init>(r4)
            r0[r1] = r2
        L17:
            r4 = r0[r1]
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.e.a(android.database.sqlite.SQLiteDatabase):j5.c");
    }

    public synchronized i5.b b() {
        this.f276860f = false;
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (!this.f276860f) {
            return a(writableDatabase);
        }
        close();
        return b();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        super.close();
        this.f276858d[0] = null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase);
        this.f276859e.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0020  */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.database.sqlite.SQLiteDatabase r6) {
        /*
            r5 = this;
            j5.c r6 = r5.a(r6)
            i5.c r0 = r5.f276859e
            e5.t r0 = (e5.t) r0
            r0.getClass()
            java.lang.String r1 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            android.database.Cursor r1 = r6.i(r1)
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L6c
            r3 = 0
            if (r2 == 0) goto L20
            int r2 = r1.getInt(r3)     // Catch: java.lang.Throwable -> L6c
            if (r2 != 0) goto L20
            r2 = 1
            goto L21
        L20:
            r2 = r3
        L21:
            r1.close()
            e5.r r1 = r0.f218626c
            r1.a(r6)
            if (r2 != 0) goto L4a
            e5.s r2 = r1.b(r6)
            boolean r4 = r2.f218623a
            if (r4 == 0) goto L34
            goto L4a
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r1)
            java.lang.String r1 = r2.f218624b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L4a:
            r0.c(r6)
            u5.v r1 = (u5.v) r1
            int r6 = androidx.work.impl.WorkDatabase_Impl.f8155s
            androidx.work.impl.WorkDatabase_Impl r6 = r1.f369960b
            java.util.List r0 = r6.f218619g
            if (r0 == 0) goto L6b
            int r0 = r0.size()
        L5b:
            if (r3 >= r0) goto L6b
            java.util.List r1 = r6.f218619g
            java.lang.Object r1 = r1.get(r3)
            e5.n r1 = (e5.n) r1
            r1.getClass()
            int r3 = r3 + 1
            goto L5b
        L6b:
            return
        L6c:
            r6 = move-exception
            r1.close()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.e.onCreate(android.database.sqlite.SQLiteDatabase):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) {
        this.f276860f = true;
        ((t) this.f276859e).b(a(sQLiteDatabase), i16, i17);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0025  */
    @Override // android.database.sqlite.SQLiteOpenHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onOpen(android.database.sqlite.SQLiteDatabase r11) throws android.database.SQLException {
        /*
            Method dump skipped, instructions count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.e.onOpen(android.database.sqlite.SQLiteDatabase):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i16, int i17) {
        this.f276860f = true;
        this.f276859e.b(a(sQLiteDatabase), i16, i17);
    }
}
