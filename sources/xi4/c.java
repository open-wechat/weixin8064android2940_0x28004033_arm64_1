package xi4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import java.util.HashMap;
import java.util.Map;
import rg0.j1;

/* loaded from: classes.dex */
public class c {

    /* renamed from: c */
    public static c f424039c;

    /* renamed from: a */
    public d f424040a;

    /* renamed from: b */
    public final Map f424041b = new HashMap();

    public static c c() {
        if (f424039c == null) {
            f424039c = new c();
        }
        return f424039c;
    }

    public a a(String str, String str2) {
        d dVarD = d();
        Cursor cursorRawQuery = dVarD.rawQuery(String.format("select * from %s where %s=\"%s\"", "WebViewData", "appIdKey", dVarD.R0(str, str2)), new String[0]);
        a aVar = new a();
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                aVar.convertFrom(cursorRawQuery);
            }
            cursorRawQuery.close();
        }
        return aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            java.lang.String r0 = "MicroMsg.WebViewDataCenter"
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = xi4.d.d1()
            r1.append(r5)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6     // Catch: java.lang.Exception -> L44
            r1.<init>(r8)     // Catch: java.lang.Exception -> L44
            boolean r8 = r1.m()     // Catch: java.lang.Exception -> L44
            if (r8 != 0) goto L2d
            return r2
        L2d:
            java.io.InputStream r8 = com.tencent.mm.vfs.w6.D(r1)     // Catch: java.lang.Exception -> L44
            long r5 = r1.z()     // Catch: java.lang.Exception -> L42
            int r1 = (int) r5     // Catch: java.lang.Exception -> L42
            byte[] r1 = new byte[r1]     // Catch: java.lang.Exception -> L42
            r8.read(r1)     // Catch: java.lang.Exception -> L42
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Exception -> L42
            r5.<init>(r1)     // Catch: java.lang.Exception -> L42
            r2 = r5
            goto L5b
        L42:
            r1 = move-exception
            goto L46
        L44:
            r1 = move-exception
            r8 = r2
        L46:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "read PageCache err: "
            r5.<init>(r6)
            java.lang.String r1 = r1.getMessage()
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)
        L5b:
            if (r8 == 0) goto L60
            r8.close()     // Catch: java.io.IOException -> L60
        L60:
            long r5 = java.lang.System.currentTimeMillis()
            long r5 = r5 - r3
            java.lang.Long r8 = java.lang.Long.valueOf(r5)
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r1 = "PageCache getPageCache time:%d"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: xi4.c.b(java.lang.String):java.lang.String");
    }

    public d d() {
        if (this.f424040a == null) {
            j1.i();
            this.f424040a = new d(j1.u().f345459f);
        }
        return this.f424040a;
    }

    public final boolean e(String str, String str2, String str3, String str4, String str5, boolean z16, long j16, String str6) {
        long j17;
        d dVarD = d();
        Cursor cursorRawQuery = dVarD.rawQuery(String.format("select %s from %s where %s=\"%s\"", "size", "WebViewData", "appIdKey", dVarD.R0(str, str2)), new String[0]);
        if (cursorRawQuery == null) {
            j17 = 0;
        } else {
            j17 = cursorRawQuery.moveToFirst() ? cursorRawQuery.getLong(0) : 0L;
            cursorRawQuery.close();
        }
        long j18 = j16 - j17;
        HashMap map = (HashMap) this.f424041b;
        long jLongValue = (map.containsKey(str) ? ((Long) map.get(str)).longValue() : d().S0(str)) + j18;
        long j19 = jLongValue - (str.equals("wx62d9035fd4fd2059") ? DownloadHelper.SAVE_LENGTH : 10485760L);
        m2.j("MicroMsg.WebViewDataCenter", "prevSize = %d, valueSize = %d, diffSize = %d, newAppSize = %d, expireSize = %d", Long.valueOf(j17), Long.valueOf(j16), Long.valueOf(j18), Long.valueOf(jLongValue), Long.valueOf(j19));
        if (j19 > 0 && !z16) {
            return false;
        }
        wi4.a.a(new b(this, j19, str, jLongValue, str3, str2, str4, str5, str6));
        return true;
    }
}
