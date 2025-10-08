package vl1;

import android.os.Process;
import com.tencent.mm.feature.performance.p4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.wcdb.database.SQLiteDatabase;
import java.util.HashSet;
import java.util.concurrent.ArrayBlockingQueue;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SQLiteDatabase f384251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayBlockingQueue f384252e;

    public l(SQLiteDatabase sQLiteDatabase, ArrayBlockingQueue arrayBlockingQueue) {
        this.f384251d = sQLiteDatabase;
        this.f384252e = arrayBlockingQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x xVar = x.f384279a;
        SQLiteDatabase sQLiteDatabase = this.f384251d;
        ArrayBlockingQueue arrayBlockingQueue = this.f384252e;
        ((p4) x.b(xVar)).b(15);
        int iMyTid = Process.myTid();
        x.a(xVar).add(Integer.valueOf(iMyTid));
        try {
            HashSet hashSet = new HashSet(x.f384284f);
            sQLiteDatabase.beginTransaction();
            while (true) {
                try {
                    try {
                        oh5.l lVar = (oh5.l) arrayBlockingQueue.take();
                        String str = (String) lVar.f319907d;
                        long jLongValue = ((Number) lVar.f319908e).longValue();
                        if (str == null) {
                            break;
                        } else if (!hashSet.contains(Long.valueOf(jLongValue)) && !w6.k(str)) {
                            x.f384279a.l().k3(jLongValue, true, null);
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.CalcWxNewService", e16, "Cannot refresh invalid files.", new Object[0]);
                        if (sQLiteDatabase.inTransaction()) {
                        }
                    }
                } finally {
                    if (sQLiteDatabase.inTransaction()) {
                        sQLiteDatabase.endTransaction();
                    }
                }
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            x.a(xVar).remove(Integer.valueOf(iMyTid));
            ((p4) x.b(xVar)).a(15);
        }
    }
}
