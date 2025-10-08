package xu4;

import com.tencent.matrix.lifecycle.owners.ProcessDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.base.WCDBException;
import com.tencent.wcdb.core.Database;

/* loaded from: classes10.dex */
public final class r implements Database.ExceptionTracer, Database.SQLTracer {

    /* renamed from: a, reason: collision with root package name */
    public static w f427841a;

    /* renamed from: b, reason: collision with root package name */
    public static boolean f427842b;

    /* renamed from: c, reason: collision with root package name */
    public static final r f427843c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f427844d;

    static {
        w wVar = new w();
        f427841a = wVar;
        f427842b = false;
        r rVar = new r();
        f427843c = rVar;
        Database.setSoftHeapLimit(wVar.f427847a);
        Database.setAutoCheckpointMinFrames(f427841a.f427848b);
        Database.globalTraceException(rVar);
        ProcessDeepBackgroundOwner.INSTANCE.addLifecycleCallback(new s());
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new t());
        f427844d = System.nanoTime() % 10 == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009e A[LOOP:0: B:8:0x0036->B:19:0x009e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7 A[EDGE_INSN: B:49:0x00b7->B:21:0x00b7 BREAK  A[LOOP:0: B:8:0x0036->B:19:0x009e], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.wcdb.core.Database a(java.lang.String r22, java.util.List r23, int r24) {
        /*
            Method dump skipped, instructions count: 417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xu4.r.a(java.lang.String, java.util.List, int):com.tencent.wcdb.core.Database");
    }

    @Override // com.tencent.wcdb.core.Database.SQLTracer
    public void onTrace(long j16, String str, long j17, String str2, String str3) {
        String strSubstring;
        if (str == null) {
            strSubstring = "(null)";
        } else {
            z7 z7VarA = z7.a(str);
            String str4 = z7VarA.f199965f;
            if (str4 != null) {
                String strK = e8.k(str4, false, false);
                if (!str4.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            strSubstring = z7VarA.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
        }
        StringBuilder sb6 = new StringBuilder(256);
        sb6.append('[');
        sb6.append(strSubstring);
        sb6.append("] >>> ");
        sb6.append(str2);
        if (str3 != null && !str3.isEmpty()) {
            sb6.append(APLogFileUtil.SEPARATOR_LOG);
            sb6.append(str3);
        }
        m2.j("MicroMsg.NewDB", sb6.toString(), null);
    }

    @Override // com.tencent.wcdb.core.Database.ExceptionTracer
    public void onTrace(WCDBException wCDBException) {
        int i16 = u.f427845a[wCDBException.level.ordinal()];
        if (i16 == 1 || i16 == 2) {
            m2.e("WCDB", wCDBException.toStringForLog(), null);
            if (f427844d) {
                String strSql = wCDBException.sql();
                ql3.f.INSTANCE.c(14225, 0, wCDBException.code, Long.valueOf(wCDBException.tag()), 0, wCDBException.extendCode(), wCDBException.message(), strSql == null ? "" : strSql.replace(',', ';'), wCDBException.path());
                return;
            }
            return;
        }
        if (i16 == 3) {
            m2.s("WCDB", wCDBException.toStringForLog(), null);
        } else {
            if (i16 != 4) {
                return;
            }
            m2.j("WCDB", wCDBException.toStringForLog(), null);
        }
    }
}
