package nt0;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class ca implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ da f314153d;

    public ca(da daVar) {
        this.f314153d = daVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("SELECT count(*) FROM ");
        da daVar = this.f314153d;
        sb6.append(daVar.O0(20));
        Cursor cursorA = daVar.f314178d.a(sb6.toString(), null, 2);
        int i16 = cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        cursorA.close();
        if (i16 > 1000) {
            daVar.f314178d.i("readerappnews1", String.format("DELETE FROM %s WHERE %s IN ( SELECT %s FROM %s ORDER BY %s LIMIT %d )", "readerappnews1", "time", "time", "readerappnews1", "time", 100));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReaderAppInfoStorage", "deleteOldData delete cost: %d, count: %d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(i16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReaderAppInfoStorage", "deleteOldData count: %d", Integer.valueOf(i16));
        }
        da.f314177f = false;
    }
}
