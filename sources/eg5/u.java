package eg5;

import gg5.u3;
import gg5.v0;
import gg5.w3;
import gg5.x3;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class u extends v0 {

    /* renamed from: f, reason: collision with root package name */
    public b f221280f = null;

    /* renamed from: g, reason: collision with root package name */
    public r f221281g = null;

    /* renamed from: h, reason: collision with root package name */
    public int f221282h = 0;

    /* renamed from: i, reason: collision with root package name */
    public Timer f221283i = null;

    /* renamed from: j, reason: collision with root package name */
    public long f221284j = 0;

    public static void k(r rVar, b bVar) {
        u uVar = new u();
        uVar.f221280f = bVar;
        uVar.f221281g = rVar;
        uVar.f221282h = 0;
        uVar.f221284j = System.currentTimeMillis();
        uVar.e(uVar.f221281g);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:25|130|26|126|27|(9:29|114|30|(1:32)|33|34|128|35|(9:36|(2:38|(1:133)(5:46|110|47|(2:49|135)(2:50|134)|51))(1:132)|56|57|120|81|(2:116|83)|(1:87)|(1:91)))(4:60|122|61|62)|118|63|(2:108|65)|(1:69)|91) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c4, code lost:
    
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
    
        r15.close();
        r13.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cd, code lost:
    
        r12.disconnect();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d4, code lost:
    
        gg5.w3.c(r10, "task close failed, error:" + r0);
        r6.f221269c = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0102, code lost:
    
        r5 = r10;
        gg5.w3.f(r5, "response headers:\n" + m(r12.getHeaderFields()));
        r6.f221275i = r12.getHeaderField("X-NWS-LOG-UUID");
        r6.f221276j = r12.getHeaderField("X-COS-META-MD5");
        r6.f221277k = r12.getHeaderField("server_ip");
        r6.f221278l = new java.text.SimpleDateFormat(com.tencent.tav.coremedia.TimeUtil.YYYY2MM2DD_HH1MM1SS).format(new java.util.Date());
        gg5.w3.f(r5, "response, uuid:" + r6.f221275i + ", md5:" + r6.f221276j + ", serverip:" + r6.f221277k + ", downloadTime:" + r6.f221278l);
        r6.f221273g = r7;
        r6.f221272f = java.lang.System.currentTimeMillis() - r17.f221284j;
        r6.f221279m = java.net.InetAddress.getByName(r11.getHost()).getHostAddress();
        r0 = new java.lang.StringBuilder();
        r0.append("response, DNSServerIP:");
        r0.append(r6.f221277k);
        gg5.w3.f(r5, r0.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01b1, code lost:
    
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01d8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01f8 A[Catch: IOException -> 0x01f4, TRY_LEAVE, TryCatch #4 {IOException -> 0x01f4, blocks: (B:83:0x01f0, B:87:0x01f8), top: B:116:0x01f0 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0204 A[PHI: r12
  0x0204: PHI (r12v2 java.net.HttpURLConnection) = (r12v3 java.net.HttpURLConnection), (r12v6 java.net.HttpURLConnection), (r12v6 java.net.HttpURLConnection) binds: [B:90:0x0202, B:68:0x01cc, B:69:0x01ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // gg5.v0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(java.lang.Object[] r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: eg5.u.d(java.lang.Object[]):java.lang.Object");
    }

    @Override // gg5.v0
    public void g(Object obj) {
        int i16;
        t tVar = (t) obj;
        if (tVar == null) {
            tVar = new t();
            tVar.f221269c = -10004;
            w3.a("XWebHttpTask", "invalid params para onPostExecute");
        }
        if (tVar.f221269c == 0) {
            w3.a("XWebHttpTask", "task succeed!");
            this.f221280f.a(tVar);
            return;
        }
        w3.a("XWebHttpTask", "task failed! mRetCode = " + tVar.f221269c + " mRetrytimes = " + this.f221282h);
        int i17 = this.f221282h;
        if (!((i17 >= 2 || (i16 = tVar.f221269c) == -10001 || i16 == -10004) ? false : true)) {
            this.f221280f.d(tVar);
            return;
        }
        this.f221282h = i17 + 1;
        w3.a("XWebHttpTask", "task retry! mRetrytimes = " + this.f221282h);
        Timer timer = new Timer();
        this.f221283i = timer;
        timer.schedule(new q(this), this.f221282h * 3000);
    }

    @Override // gg5.v0
    public void h() {
    }

    @Override // gg5.v0
    public void i(Object[] objArr) {
        s[] sVarArr = (s[]) objArr;
        if (sVarArr.length != 1) {
            return;
        }
        this.f221280f.c(sVarArr[0]);
    }

    public final String l() {
        StringBuilder sb6 = new StringBuilder("XWebSdk/20250904 ");
        sb6.append("XWebApk/" + XWalkEnvironment.h() + " ");
        sb6.append("XWebGrayValue/" + u3.b() + " ");
        sb6.append("XWebTodayGrayValue/" + u3.c() + " ");
        sb6.append("XWebGrayValue2/" + x3.a("XWEB_USER_INFO", false).getInt("USER_ID", 0) + " ");
        sb6.append("ABI/" + gg5.a.b() + " ");
        sb6.append("APPINFO/dump (" + XWalkEnvironment.dumpAppInfo() + ") ");
        sb6.append("ProcessName/" + XWalkEnvironment.getProcessName() + " ");
        return sb6.toString();
    }

    public String m(Map map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb6.append(entry.getKey() == null ? "null" : (String) entry.getKey());
            sb6.append(" : ");
            List<String> list = (List) entry.getValue();
            if (list != null && list.size() > 0) {
                for (String str : list) {
                    if (str == null) {
                        str = "null";
                    }
                    sb6.append(str);
                }
            }
            sb6.append("\n");
        }
        return sb6.toString();
    }
}
