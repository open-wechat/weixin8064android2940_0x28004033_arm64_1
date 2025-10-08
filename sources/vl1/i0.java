package vl1;

import com.tencent.mm.storage.i8;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import rd5.t0;

/* loaded from: classes10.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f384242d = new i0();

    public i0() {
        super(3);
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws ExecutionException, InterruptedException {
        ((Number) obj).intValue();
        xl1.i storage = (xl1.i) obj2;
        CancellationSignal cancellationSignal = (CancellationSignal) obj3;
        kotlin.jvm.internal.o.g(storage, "storage");
        long jH2 = storage.H2(7, -1L);
        long jH22 = storage.H2(8, -1L);
        if (jH22 < 0) {
            jH22 = DatabaseUtils.longForQuery(storage.K1(), "SELECT max(rowId) FROM WxFileIndex3", null);
            storage.C3(8, Long.valueOf(jH22));
        }
        int i16 = 1;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(32, true);
        int i17 = 0;
        ArrayBlockingQueue arrayBlockingQueue2 = new ArrayBlockingQueue(32, false);
        for (int i18 = 1; i18 < 33; i18++) {
            arrayBlockingQueue2.add(new g0(null, 0L, 0L, 7, null));
        }
        de5.c cVarA = ((t0) t0.f344539d).a(new h0(storage, arrayBlockingQueue, arrayBlockingQueue2));
        try {
            int i19 = 2;
            Cursor cursorRawQuery = storage.K1().rawQuery("SELECT DISTINCT rowId, msgId, username FROM WxFileIndex3 WHERE rowId > ? AND rowId <= ? ORDER BY rowId", new Long[]{Long.valueOf(jH2), Long.valueOf(jH22)}, cancellationSignal);
            int i26 = 0;
            while (cursorRawQuery.moveToNext()) {
                try {
                    long j16 = cursorRawQuery.getLong(i17);
                    long j17 = cursorRawQuery.getLong(i16);
                    String string = cursorRawQuery.getString(i19);
                    i8 i8VarN = sn0.g0.U0.n(string, j17);
                    if (i8VarN != null) {
                        i26++;
                        if (i8VarN.J0() == i16) {
                            Object objTake = arrayBlockingQueue2.take();
                            g0 g0Var = (g0) objTake;
                            kotlin.jvm.internal.o.d(string);
                            g0Var.getClass();
                            g0Var.f384234a = string;
                            g0Var.f384235b = j17;
                            g0Var.f384236c = j16;
                            arrayBlockingQueue.put(objTake);
                        }
                        if ((i26 & 127) == 0) {
                            try {
                                Object objTake2 = arrayBlockingQueue2.take();
                                g0 g0Var2 = (g0) objTake2;
                                g0Var2.getClass();
                                g0Var2.f384234a = "";
                                g0Var2.f384235b = 0L;
                                g0Var2.f384236c = j16;
                                arrayBlockingQueue.put(objTake2);
                            } catch (Throwable th6) {
                                th = th6;
                                jH2 = j16;
                                Throwable th7 = th;
                                try {
                                    throw th7;
                                } catch (Throwable th8) {
                                    ai5.b.a(cursorRawQuery, th7);
                                    throw th8;
                                }
                            }
                        }
                        jH2 = j16;
                    }
                    i19 = 2;
                    i16 = 1;
                    i17 = 0;
                } catch (Throwable th9) {
                    th = th9;
                }
            }
            ai5.b.a(cursorRawQuery, null);
            Object objTake3 = arrayBlockingQueue2.take();
            g0 g0Var3 = (g0) objTake3;
            g0Var3.getClass();
            g0Var3.f384234a = "";
            g0Var3.f384235b = 1L;
            g0Var3.f384236c = jH2;
            arrayBlockingQueue.put(objTake3);
            cVarA.get();
            return oh5.f0.f319900a;
        } catch (Throwable th10) {
            Object objTake4 = arrayBlockingQueue2.take();
            g0 g0Var4 = (g0) objTake4;
            g0Var4.getClass();
            g0Var4.f384234a = "";
            g0Var4.f384235b = 1L;
            g0Var4.f384236c = jH2;
            arrayBlockingQueue.put(objTake4);
            cVarA.get();
            throw th10;
        }
    }
}
