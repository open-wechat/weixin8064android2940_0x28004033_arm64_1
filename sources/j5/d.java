package j5;

import android.database.DatabaseErrorHandler;

/* loaded from: classes11.dex */
public class d implements DatabaseErrorHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i5.c f276856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c[] f276857b;

    public d(i5.c cVar, c[] cVarArr) {
        this.f276856a = cVar;
        this.f276857b = cVarArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    @Override // android.database.DatabaseErrorHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCorruption(android.database.sqlite.SQLiteDatabase r4) {
        /*
            r3 = this;
            j5.c[] r0 = r3.f276857b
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
            i5.c r0 = r3.f276856a
            r0.getClass()
            android.database.sqlite.SQLiteDatabase r1 = r4.f276855d
            r1.getPath()
            android.database.sqlite.SQLiteDatabase r1 = r4.f276855d
            boolean r2 = r1.isOpen()
            if (r2 != 0) goto L33
            java.lang.String r4 = r1.getPath()
            r0.a(r4)
            goto L82
        L33:
            r2 = 0
            java.util.List r2 = r1.getAttachedDbs()     // Catch: java.lang.Throwable -> L39 android.database.sqlite.SQLiteException -> L3b
            goto L3b
        L39:
            r4 = move-exception
            goto L3f
        L3b:
            r4.close()     // Catch: java.lang.Throwable -> L39 java.io.IOException -> L61
            goto L61
        L3f:
            if (r2 == 0) goto L59
            java.util.Iterator r1 = r2.iterator()
        L45:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L60
            java.lang.Object r2 = r1.next()
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.second
            java.lang.String r2 = (java.lang.String) r2
            r0.a(r2)
            goto L45
        L59:
            java.lang.String r1 = r1.getPath()
            r0.a(r1)
        L60:
            throw r4
        L61:
            if (r2 == 0) goto L7b
            java.util.Iterator r4 = r2.iterator()
        L67:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L82
            java.lang.Object r1 = r4.next()
            android.util.Pair r1 = (android.util.Pair) r1
            java.lang.Object r1 = r1.second
            java.lang.String r1 = (java.lang.String) r1
            r0.a(r1)
            goto L67
        L7b:
            java.lang.String r4 = r1.getPath()
            r0.a(r4)
        L82:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.d.onCorruption(android.database.sqlite.SQLiteDatabase):void");
    }
}
