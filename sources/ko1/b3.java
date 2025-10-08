package ko1;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class b3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f291844d;

    public b3(w2 w2Var, x2 x2Var) {
        this.f291844d = w2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x000e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.List r14) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ko1.b3.a(java.util.List):void");
    }

    @Override // java.lang.Runnable
    public void run() {
        xl1.i iVarL = vl1.x.f384279a.l();
        final w2 w2Var = this.f291844d;
        String str = w2Var.f292514g;
        iVarL.getClass();
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long[] jArr = new long[2];
        try {
            Cursor cursorA = iVarL.f424677d.a("SELECT min(msgtime), max(msgtime) FROM WxFileIndex3 WHERE username = ?", new String[]{str}, 0);
            if (cursorA != null) {
                try {
                    if (cursorA.moveToFirst()) {
                        jArr[0] = cursorA.getLong(0);
                        jArr[1] = cursorA.getLong(1);
                    }
                } finally {
                }
            }
            if (cursorA != null) {
                cursorA.close();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxFileIndexStorage", e16, " sql [%s]", "SELECT min(msgtime), max(msgtime) FROM WxFileIndex3 WHERE username = ?");
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxFileIndexStorage", "getMediaMsgTimeByUsername [%s] cost[%d]", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        jArr[0] = Math.max(jArr[0], w2Var.f292516i) - 1;
        long jMin = Math.min(jArr[1], w2Var.f292517m);
        jArr[1] = jMin;
        long jMax = Math.max(jMin - 604800000, jArr[0]);
        try {
            if (w2Var.f292519o) {
                return;
            }
            if (jMax == jMin) {
                jMax--;
            }
            a(vl1.x.f384279a.l().o2(w2Var.f292514g, jMin, jMax, w2Var.f292515h, true, true, false));
            if (!w2Var.f292519o) {
                com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: ko1.w2$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        w2Var.notifyDataSetChanged();
                    }
                });
            }
            while (true) {
                long j16 = jMax;
                if (w2Var.f292519o) {
                    return;
                }
                long j17 = jArr[0];
                if (j16 <= j17) {
                    return;
                }
                jMax = Math.max(j16 - 15552000000L, j17);
                if (jMax == j16) {
                    jMax--;
                }
                a(vl1.x.f384279a.l().o2(w2Var.f292514g, j16, jMax, w2Var.f292515h, true, true, false));
                if (!w2Var.f292519o) {
                    com.tencent.mm.sdk.platformtools.x3.h(new Runnable() { // from class: ko1.w2$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            w2Var.notifyDataSetChanged();
                        }
                    });
                }
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CleanChattingDetailAdapter", e17, "", new Object[0]);
        }
    }
}
