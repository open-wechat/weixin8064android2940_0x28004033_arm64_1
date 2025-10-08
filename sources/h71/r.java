package h71;

import android.net.Uri;
import android.os.StatFs;
import android.text.TextUtils;
import android.webkit.URLUtil;
import c71.t1;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class r {

    /* renamed from: m */
    public static final AtomicInteger f259591m = new AtomicInteger(10000);

    /* renamed from: n */
    public static final AtomicInteger f259592n = new AtomicInteger(10000);

    /* renamed from: c */
    public f71.b f259595c;

    /* renamed from: d */
    public int f259596d;

    /* renamed from: e */
    public ServerSocket f259597e;

    /* renamed from: f */
    public final ExecutorService f259598f;

    /* renamed from: g */
    public final v f259599g;

    /* renamed from: a */
    public int f259593a = 0;

    /* renamed from: b */
    public boolean f259594b = true;

    /* renamed from: h */
    public final Map f259600h = new HashMap();

    /* renamed from: i */
    public final ConcurrentHashMap f259601i = new ConcurrentHashMap(8, 0.75f, 2);

    /* renamed from: j */
    public final Map f259602j = new ConcurrentHashMap();

    /* renamed from: k */
    public final Map f259603k = new ConcurrentHashMap();

    /* renamed from: l */
    public final Map f259604l = new ConcurrentHashMap();

    public r() throws InterruptedException {
        long availableBlocks;
        String strB = e71.a.a().b();
        j71.g.p(4, "VideoProxy", "initCache, cache dir:" + e71.a.a().b(), null);
        if (TextUtils.isEmpty(strB)) {
            this.f259595c = null;
            ((bf1.c) e71.a.a().f219505n).g(-1);
            ((t1) e71.a.a().f219506o).f19972a.f19979e = false;
        } else if (TextUtils.isEmpty(strB)) {
            availableBlocks = -1;
            long jMin = Math.min(availableBlocks, e71.a.a().f219501j);
            j71.g.p(4, "VideoProxy", "initCache, cache availableSpace=" + jMin, null);
            f71.k kVar = new f71.k(jMin);
            j71.p.b(new m(this, strB, jMin, kVar), "VideoProxy");
            this.f259595c = new f71.m(new r6(strB), kVar);
        } else {
            try {
                StatFs statFs = new StatFs(strB);
                availableBlocks = statFs.getAvailableBlocks() * statFs.getBlockSize();
            } catch (Exception unused) {
            }
            long jMin2 = Math.min(availableBlocks, e71.a.a().f219501j);
            j71.g.p(4, "VideoProxy", "initCache, cache availableSpace=" + jMin2, null);
            f71.k kVar2 = new f71.k(jMin2);
            j71.p.b(new m(this, strB, jMin2, kVar2), "VideoProxy");
            this.f259595c = new f71.m(new r6(strB), kVar2);
        }
        StringBuilder sb6 = new StringBuilder("initCache, cache:");
        String str = this.f259595c;
        sb6.append(str == null ? "null" : str);
        j71.g.p(4, "VideoProxy", sb6.toString(), null);
        this.f259599g = new v();
        this.f259598f = new j71.n(10, 10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        try {
            ServerSocket serverSocket = new ServerSocket(j71.g.b(5), 10, InetAddress.getByName("0.0.0.0"));
            this.f259597e = serverSocket;
            this.f259596d = serverSocket.getLocalPort();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new q(this, countDownLatch), "video_proxy_wait_for_connection_thread").start();
            countDownLatch.await();
            j71.g.p(4, "VideoProxy", "proxy server start success, port:" + this.f259596d, null);
            ((bf1.c) e71.a.a().f219505n).g(0);
            ((t1) e71.a.a().f219506o).getClass();
        } catch (IOException | IllegalStateException | InterruptedException e16) {
            ((ThreadPoolExecutor) this.f259598f).shutdown();
            j71.g.p(6, "VideoProxy", "proxy server start failed " + j71.g.h(e16, false), null);
            ((bf1.c) e71.a.a().f219505n).g(-2);
            ((t1) e71.a.a().f219506o).f19972a.f19979e = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 23, insn: 0x09e4: MOVE (r20 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r23 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:860:0x09e3 */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x01e1 A[Catch: all -> 0x0193, Exception -> 0x0197, e -> 0x019b, TRY_ENTER, TRY_LEAVE, TryCatch #37 {e -> 0x019b, Exception -> 0x0197, all -> 0x0193, blocks: (B:519:0x0178, B:521:0x0181, B:534:0x01b3, B:535:0x01c6, B:539:0x01e1, B:543:0x01fa, B:546:0x020a, B:549:0x021a, B:551:0x022a), top: B:924:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:543:0x01fa A[Catch: all -> 0x0193, Exception -> 0x0197, e -> 0x019b, TRY_ENTER, TRY_LEAVE, TryCatch #37 {e -> 0x019b, Exception -> 0x0197, all -> 0x0193, blocks: (B:519:0x0178, B:521:0x0181, B:534:0x01b3, B:535:0x01c6, B:539:0x01e1, B:543:0x01fa, B:546:0x020a, B:549:0x021a, B:551:0x022a), top: B:924:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x020a A[Catch: all -> 0x0193, Exception -> 0x0197, e -> 0x019b, TRY_ENTER, TRY_LEAVE, TryCatch #37 {e -> 0x019b, Exception -> 0x0197, all -> 0x0193, blocks: (B:519:0x0178, B:521:0x0181, B:534:0x01b3, B:535:0x01c6, B:539:0x01e1, B:543:0x01fa, B:546:0x020a, B:549:0x021a, B:551:0x022a), top: B:924:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:585:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:813:0x08be A[Catch: all -> 0x0944, TRY_LEAVE, TryCatch #18 {all -> 0x0944, blocks: (B:811:0x08b8, B:813:0x08be), top: B:888:0x08b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:830:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:840:0x0965 A[Catch: all -> 0x09e7, TRY_LEAVE, TryCatch #36 {all -> 0x09e7, blocks: (B:838:0x095f, B:840:0x0965), top: B:897:0x095f }] */
    /* JADX WARN: Removed duplicated region for block: B:857:0x09c9 A[Catch: all -> 0x09e2, TRY_ENTER, TryCatch #34 {all -> 0x09e2, blocks: (B:831:0x0926, B:832:0x0943, B:857:0x09c9, B:858:0x09e1), top: B:896:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:874:0x0a22  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x09ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:894:0x0a07 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:920:0x0254 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:941:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r17v4, types: [com.tencent.mm.vfs.r6] */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v64 */
    /* JADX WARN: Type inference failed for: r17v65 */
    /* JADX WARN: Type inference failed for: r17v66 */
    /* JADX WARN: Type inference failed for: r17v69 */
    /* JADX WARN: Type inference failed for: r17v70 */
    /* JADX WARN: Type inference failed for: r17v71 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.regex.Pattern] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.vfs.r6 a(g71.g r46, g71.i r47, java.lang.String r48, h71.s r49) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h71.r.a(g71.g, g71.i, java.lang.String, h71.s):com.tencent.mm.vfs.r6");
    }

    public String b(String str, boolean z16, boolean z17, String str2, int i16) {
        String str3;
        boolean z18;
        String str4;
        boolean z19;
        String strEncode;
        String strEncode2;
        String str5;
        String str6 = str;
        if (e71.a.a().f219494c && this.f259593a <= 3) {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f259598f;
            if (!threadPoolExecutor.isShutdown() && !threadPoolExecutor.isTerminated()) {
                if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
                    str3 = str6;
                    z18 = z17;
                } else {
                    int i17 = j71.g.f278081a;
                    String strConcat = (TextUtils.isEmpty(str) || !str6.startsWith("/")) ? str6 : "file://".concat(str6);
                    if (!TextUtils.isEmpty(strConcat) && strConcat.startsWith("file:///android_asset")) {
                        str6 = strConcat;
                    } else {
                        if (!(!TextUtils.isEmpty(strConcat) && strConcat.startsWith("android.resource://"))) {
                            return strConcat;
                        }
                    }
                    str3 = str6;
                    z18 = false;
                }
                if (!j71.g.m(str3)) {
                    str4 = str2;
                    z19 = z18;
                } else {
                    if (!e71.a.a().f219497f) {
                        j71.g.p(4, "VideoProxy", "getUrl, hls proxy disabled", null);
                        return str3;
                    }
                    str4 = "application/vnd.apple.mpegurl";
                    z19 = false;
                }
                try {
                    strEncode = URLEncoder.encode(str3, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    j71.g.p(6, "VideoProxy", "invalid url " + j71.g.h(e16, false), null);
                    strEncode = "";
                }
                if (TextUtils.isEmpty(strEncode)) {
                    j71.g.p(6, "VideoProxy", "url is empty " + strEncode, null);
                    return str3;
                }
                String lastPathSegment = Uri.parse(str3).getLastPathSegment();
                StringBuilder sb6 = new StringBuilder();
                sb6.append("http://127.0.0.1:" + this.f259596d);
                sb6.append("/");
                sb6.append(lastPathSegment);
                sb6.append("?url=");
                sb6.append(strEncode);
                String string = sb6.toString();
                if (z19) {
                    string = string + "&enableCache=1";
                }
                if (i16 == 90 || i16 == 10 || i16 == -1) {
                    string = string + "&priority=" + i16;
                }
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        strEncode2 = URLEncoder.encode(str4, rv.f32703b);
                    } catch (UnsupportedEncodingException unused) {
                        j71.g.p(6, "VideoProxy", "unable to encode contentType " + str4, null);
                        strEncode2 = null;
                    }
                    if (!TextUtils.isEmpty(strEncode2)) {
                        string = string + "&contentType=" + strEncode2;
                    }
                }
                if (z16) {
                    str5 = System.currentTimeMillis() + "" + f259591m.getAndIncrement();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    string = string + "&id=" + str5;
                }
                String str7 = string;
                if (this.f259594b) {
                    try {
                        str7 = str7 + "&secret=" + j71.l.b("des", j71.l.c(), j71.g.u(str3));
                    } catch (Exception e17) {
                        j71.g.p(6, "VideoProxy", "encode failed:" + j71.g.h(e17, false), null);
                        this.f259594b = false;
                    }
                }
                j71.g.p(4, "VideoProxy", "getUrl, url:" + str3 + ", proxyUrl:" + str7, null);
                return str7;
            }
        }
        j71.g.p(4, "VideoProxy", "getUrl, proxy disabled or server shutdown", null);
        ((t1) e71.a.a().f219506o).f19972a.f19979e = false;
        return (TextUtils.isEmpty(str) || !str6.startsWith("/")) ? str6 : "file://".concat(str6);
    }

    public final o c(g71.g gVar, g71.i iVar, String str, String str2, s sVar, Socket socket, String str3, long j16, long j17, long j18) throws IOException {
        v vVar = this.f259599g;
        Map map = this.f259600h;
        o oVar = new o(this, null);
        oVar.f259581a = j16;
        j71.g.p(4, str2, "openDataSource, dataSpec=" + iVar.toString(), null);
        if (j71.g.m(str)) {
            try {
                r6 r6VarA = e71.a.a().f219508q != null ? ((jf.a) e71.a.a().f219508q).a(str) : null;
                if (r6VarA == null || !r6VarA.m()) {
                    oVar.f259584d = a(gVar, iVar, str, sVar);
                } else {
                    oVar.f259584d = r6VarA;
                }
                if (oVar.f259584d == null) {
                    if (sVar.f259613h == 90) {
                        oVar.f259581a = j71.g.f(18, j17);
                        s.e.a(((HashMap) map).get(str3));
                    }
                    j71.g.p(4, str2, "openDataSource, localPlaylist generate fail, see previous logs", null);
                    try {
                        socket.close();
                    } catch (IOException e16) {
                        j71.g.p(6, str2, "openDataSource, socket close exception", e16);
                    }
                    vVar.d(sVar);
                    if (sVar.a(2)) {
                        sVar.s(256);
                        j71.g.p(4, str2, "openDataSource, videoRequest is interrupted:" + sVar, null);
                        sVar.c();
                    } else {
                        sVar.s(CdnLogic.kAppTypeFestivalImage);
                    }
                    oVar.f259582b = true;
                    return oVar;
                }
                j71.g.p(4, str2, "openDataSource, localPlaylist generate success:" + oVar.f259584d.toString(), null);
                n nVar = new n(this);
                nVar.b(new g71.i(Uri.fromFile(new File(w6.i(oVar.f259584d.t(), false))), iVar.f236482b, iVar.f236483c, iVar.f236484d, iVar.f236485e, iVar.f236486f, iVar.f236487g, iVar.f236488h));
                oVar.f259583c = nVar;
            } catch (e e17) {
                j71.g.p(6, "VideoProxy/" + sVar.f259611f, "openDataSource, localPlaylist generate livePlayListException " + e17, null);
                int i16 = e17.getCause() != null ? ((e17.getCause() instanceof g71.r) || (e17.getCause() instanceof g71.s)) ? 0 : 17 : 16;
                if (sVar.f259613h == 90 && i16 != 0) {
                    oVar.f259581a = j71.g.f(i16, j17);
                    s.e.a(((HashMap) map).get(str3));
                }
                try {
                    socket.close();
                } catch (IOException e18) {
                    j71.g.p(6, str2, "openDataSource, socket close exception", e18);
                }
                vVar.d(sVar);
                if (sVar.a(2)) {
                    sVar.s(256);
                    j71.g.p(4, str2, "openDataSource, videoRequest is interrupted:" + sVar, null);
                    sVar.c();
                } else {
                    sVar.s(CdnLogic.kAppTypeFestivalImage);
                }
                oVar.f259582b = true;
                return oVar;
            }
        } else {
            gVar.b(iVar);
        }
        return oVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(53:906|(6:1653|907|1698|908|1696|909)|(53:912|1703|913|(3:1590|915|(7:1665|917|1701|918|(1:920)(1:921)|(2:923|924)(1:925)|1664)(4:937|938|1677|939))(2:952|953)|1595|954|1655|955|956|1693|957|(4:959|960|1699|961)(1:983)|1631|984|(1:986)(1:987)|988|989|1614|990|991|1581|992|993|1634|994|995|(4:1691|996|997|(3:1644|999|(4:1001|1621|1002|(12:1007|1008|(5:1587|1010|1011|1593|1012)(1:1019)|1608|1020|(5:1049|1050|1610|1051|1052)(4:1024|(1:1026)(2:1027|(1:1029)(1:1030))|1031|(4:1033|1688|1034|(7:1036|(1:1709)|1049|1050|1610|1051|1052)(5:1041|1050|1610|1051|1052))(0))|1561|1583|1562|1563|(2:1604|1566)|(1:1717)(2:1575|(1:1719)(2:1579|1580)))(1:1712))(1:1711))(1:1710))|1057|(3:1072|1658|1073)(1:1079)|1617|1080|(1:1082)|1088|1686|1089|1090|1684|1091|1092|1669|1094|(2:1103|(1:1107))|1108|1231|1494|(1:1496)(1:(1:1498))|1499|(1:1501)(2:1503|(1:1505)(2:1506|(1:1508)(2:1509|(1:1511)(2:1512|(1:1514)(2:1515|(1:1517)(2:1518|(1:1520)(2:1521|(1:1523)(2:1524|(2:1529|(1:1531)(1:1532))(1:1528)))))))))|1502|1533|(3:1535|1034|1539)(1:1544)|1545|1546)|926|1595|954|1655|955|956|1693|957|(0)(0)|1631|984|(0)(0)|988|989|1614|990|991|1581|992|993|1634|994|995|(5:1691|996|997|(0)(0)|1052)|1057|(0)(0)|1617|1080|(0)|1088|1686|1089|1090|1684|1091|1092|1669|1094|(4:1099|1101|1103|(2:1105|1107))|1108|1231|1494|(0)(0)|1499|(0)(0)|1502|1533|(0)(0)|1545|1546) */
    /* JADX WARN: Can't wrap try/catch for region: R(58:906|1653|907|1698|908|1696|909|(53:912|1703|913|(3:1590|915|(7:1665|917|1701|918|(1:920)(1:921)|(2:923|924)(1:925)|1664)(4:937|938|1677|939))(2:952|953)|1595|954|1655|955|956|1693|957|(4:959|960|1699|961)(1:983)|1631|984|(1:986)(1:987)|988|989|1614|990|991|1581|992|993|1634|994|995|(4:1691|996|997|(3:1644|999|(4:1001|1621|1002|(12:1007|1008|(5:1587|1010|1011|1593|1012)(1:1019)|1608|1020|(5:1049|1050|1610|1051|1052)(4:1024|(1:1026)(2:1027|(1:1029)(1:1030))|1031|(4:1033|1688|1034|(7:1036|(1:1709)|1049|1050|1610|1051|1052)(5:1041|1050|1610|1051|1052))(0))|1561|1583|1562|1563|(2:1604|1566)|(1:1717)(2:1575|(1:1719)(2:1579|1580)))(1:1712))(1:1711))(1:1710))|1057|(3:1072|1658|1073)(1:1079)|1617|1080|(1:1082)|1088|1686|1089|1090|1684|1091|1092|1669|1094|(2:1103|(1:1107))|1108|1231|1494|(1:1496)(1:(1:1498))|1499|(1:1501)(2:1503|(1:1505)(2:1506|(1:1508)(2:1509|(1:1511)(2:1512|(1:1514)(2:1515|(1:1517)(2:1518|(1:1520)(2:1521|(1:1523)(2:1524|(2:1529|(1:1531)(1:1532))(1:1528)))))))))|1502|1533|(3:1535|1034|1539)(1:1544)|1545|1546)|926|1595|954|1655|955|956|1693|957|(0)(0)|1631|984|(0)(0)|988|989|1614|990|991|1581|992|993|1634|994|995|(5:1691|996|997|(0)(0)|1052)|1057|(0)(0)|1617|1080|(0)|1088|1686|1089|1090|1684|1091|1092|1669|1094|(4:1099|1101|1103|(2:1105|1107))|1108|1231|1494|(0)(0)|1499|(0)(0)|1502|1533|(0)(0)|1545|1546) */
    /* JADX WARN: Code restructure failed: missing block: B:1040:0x0438, code lost:
    
        throw new g71.t("invalid content", r74);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1070:0x04be, code lost:
    
        r72 = r7;
        r7 = r10;
        r21 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1093:0x055d, code lost:
    
        r4 = 5;
        j71.g.o(5, r2, r62);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1096:0x0567, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1097:0x0568, code lost:
    
        j71.g.p(r4, r2, r38, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1109:0x05c4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1110:0x05c5, code lost:
    
        r14 = r72;
        r22 = r1;
        r1 = r68;
        r11 = r6;
        r6 = r62;
        r3 = r69;
        r9 = "write response, total send ";
        r7 = " bytes, rangeStart=";
        r33 = r18;
        r67 = null;
        r18 = r0;
        r10 = r38;
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1111:0x05e5, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1112:0x05e6, code lost:
    
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r14 = r72;
        r22 = r1;
        r49 = r3;
        r3 = r62;
        r38 = r38;
        r8 = r69;
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1113:0x05fe, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1114:0x05ff, code lost:
    
        r85 = r1;
        r20 = r12;
        r1 = r38;
        r3 = r62;
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r8 = r69;
        r14 = r72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1115:0x0612, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1116:0x0613, code lost:
    
        r85 = r1;
        r19 = r3;
        r20 = r12;
        r1 = r38;
        r3 = r62;
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r8 = r69;
        r14 = r72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1117:0x0629, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1118:0x062a, code lost:
    
        r85 = r1;
        r19 = r3;
        r20 = r12;
        r1 = r38;
        r3 = r62;
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r8 = r69;
        r14 = r72;
        r9 = r68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1121:0x0653, code lost:
    
        r11 = r6;
        r33 = r18;
        r67 = null;
        r6 = r3;
        r18 = r0;
        r3 = r8;
        r7 = r13;
        r13 = r20;
        r8 = r85;
        r78 = r10;
        r10 = r1;
        r1 = r9;
        r9 = r78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1124:0x0680, code lost:
    
        r7 = r0;
        r49 = r19;
        r22 = r85;
        r38 = r1;
        r12 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1127:0x06a4, code lost:
    
        r38 = r1;
        r1 = r83;
        r78 = r21;
        r22 = r85;
        r21 = r20;
        r20 = r18;
        r18 = r0;
        r23 = r78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1128:0x06b8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1129:0x06b9, code lost:
    
        r85 = r1;
        r21 = r14;
        r1 = r38;
        r3 = r62;
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r14 = r7;
        r7 = r10;
        r10 = "write response, total send ";
        r8 = r69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1131:0x06d1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1132:0x06d2, code lost:
    
        r85 = r1;
        r14 = r7;
        r1 = r38;
        r3 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1133:0x06d9, code lost:
    
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r8 = r69;
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1134:0x06e4, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1135:0x06e5, code lost:
    
        r85 = r1;
        r14 = r7;
        r1 = r38;
        r3 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1136:0x06ec, code lost:
    
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r8 = r69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1137:0x06f4, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1138:0x06f7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1139:0x06f8, code lost:
    
        r85 = r1;
        r21 = r14;
        r1 = r38;
        r3 = r62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1140:0x0700, code lost:
    
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r14 = r7;
        r8 = r69;
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1141:0x070e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1142:0x070f, code lost:
    
        r85 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1143:0x0711, code lost:
    
        r3 = r9;
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1144:0x0713, code lost:
    
        r21 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1145:0x0716, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1146:0x0717, code lost:
    
        r85 = r1;
        r14 = r7;
        r3 = r9;
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1147:0x071d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1148:0x071e, code lost:
    
        r85 = r1;
        r14 = r7;
        r3 = r9;
        r1 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1149:0x0724, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1150:0x0725, code lost:
    
        r85 = r1;
        r83 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1151:0x072a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1152:0x072b, code lost:
    
        r85 = r1;
        r14 = r7;
        r3 = r9;
        r1 = r10;
        r18 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1153:0x0733, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1154:0x0734, code lost:
    
        r85 = r1;
        r83 = r3;
        r3 = r9;
        r1 = r10;
        r18 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1155:0x073d, code lost:
    
        r20 = r0;
        r19 = r83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1156:0x0743, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1157:0x0744, code lost:
    
        r85 = r1;
        r3 = r9;
        r1 = r10;
        r31 = r11;
        r18 = r13;
        r21 = r14;
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r19 = r77;
        r11 = r84;
        r14 = r7;
        r8 = r69;
        r7 = r12;
        r20 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1158:0x0762, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1159:0x0763, code lost:
    
        r85 = r1;
        r14 = r7;
        r3 = r9;
        r1 = r10;
        r18 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1160:0x076c, code lost:
    
        r22 = r85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1162:0x0772, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1163:0x0773, code lost:
    
        r85 = r1;
        r14 = r7;
        r3 = r9;
        r1 = r10;
        r31 = r11;
        r18 = r13;
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r8 = r69;
        r11 = r84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1164:0x0788, code lost:
    
        r22 = r85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1165:0x078c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1166:0x078d, code lost:
    
        r85 = r1;
        r14 = r7;
        r3 = r9;
        r1 = r10;
        r31 = r11;
        r18 = r13;
        r10 = "write response, total send ";
        r13 = " bytes, rangeStart=";
        r9 = r68;
        r8 = r69;
        r7 = r12;
        r19 = r77;
        r11 = r84;
        r20 = r0;
        r21 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1167:0x07aa, code lost:
    
        r38 = r1;
        r62 = r3;
        r69 = r8;
        r68 = r9;
        r33 = r18;
        r12 = r20;
        r8 = r21;
        r18 = true;
        r34 = 0;
        r1 = r85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1246:0x0a35, code lost:
    
        r3 = (g71.v) r12;
        r13 = r3.f236537d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1247:0x0a3a, code lost:
    
        r63 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1249:0x0a40, code lost:
    
        r35 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1250:0x0a44, code lost:
    
        if (r84.g() == 90) goto L1251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1252:0x0a48, code lost:
    
        if (r13 == 416) goto L1253;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1253:0x0a4a, code lost:
    
        r10 = r2;
        r1 = r14;
        r16 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1254:0x0a51, code lost:
    
        r12 = r1.c(r10, -1).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1256:0x0a5d, code lost:
    
        if (r12.hasNext() != false) goto L1679;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1257:0x0a5f, code lost:
    
        r83 = r12;
        r12 = (h71.s) r12.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1258:0x0a6d, code lost:
    
        if (r12.equals(r11) == false) goto L1259;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1259:0x0a6f, code lost:
    
        monitor-enter(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1260:0x0a70, code lost:
    
        r36 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1261:0x0a72, code lost:
    
        r10 = r12.f259616k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1264:0x0a77, code lost:
    
        if (r10 != (-1)) goto L1706;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1265:0x0a79, code lost:
    
        monitor-enter(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1266:0x0a7a, code lost:
    
        r10 = r12.f259616k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1267:0x0a7c, code lost:
    
        monitor-exit(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1268:0x0a7d, code lost:
    
        r23 = r10;
        r10 = r12.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1277:0x0a8e, code lost:
    
        r36 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1278:0x0a90, code lost:
    
        r12 = r83;
        r11 = r84;
        r10 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1279:0x0a97, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1280:0x0a98, code lost:
    
        r1 = r0;
        r12 = r16;
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1281:0x0a9f, code lost:
    
        r36 = r10;
        r10 = r19;
        r23 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1283:0x0aa7, code lost:
    
        if (r23 == (-1)) goto L1308;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1288:0x0ab1, code lost:
    
        r25 = r10.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1289:0x0ab9, code lost:
    
        if (j71.g.m(r82) == false) goto L1290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1290:0x0abb, code lost:
    
        r26 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1291:0x0abe, code lost:
    
        r26 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1292:0x0ac0, code lost:
    
        r11 = j71.e.d(r4, r14, r23, r25, r26);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1294:0x0ace, code lost:
    
        if (r10.equals(h71.b.f259553c) != false) goto L1295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1295:0x0ad0, code lost:
    
        j71.g.o(6, r2, "file type should not be unknown");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1296:0x0ad6, code lost:
    
        j71.g.o(4, r2, "write response, responseCode 416, totalLength=" + r8 + ", send response headers: " + j71.g.v(r11, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1297:0x0af9, code lost:
    
        r7.write(r11.getBytes(com.tencent.mapsdk.internal.rv.f32703b));
        r7.flush();
        r7.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1298:0x0b08, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1299:0x0b0a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1301:0x0b0c, code lost:
    
        j71.g.p(4, r2, "write response, workaround 416 error ", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1303:0x0b14, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1304:0x0b15, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1305:0x0b17, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1307:0x0b19, code lost:
    
        r36 = r2;
        r1 = r14;
        r16 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1308:0x0b1f, code lost:
    
        r11 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1309:0x0b21, code lost:
    
        if (r11 != null) goto L1627;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1310:0x0b23, code lost:
    
        j71.g.o(4, r2, "uri:" + r84.l() + ", InvalidResponseCode: \r\n" + j71.e.a(r3.f236538e));
        r6 = j71.g.i(r3.f236538e);
        r31 = j71.g.f((long) r13, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1311:0x0b53, code lost:
    
        r12 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1312:0x0b56, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1313:0x0b57, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1314:0x0b59, code lost:
    
        r12 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1315:0x0b5c, code lost:
    
        r36 = r2;
        r1 = r14;
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1316:0x0b63, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1317:0x0b64, code lost:
    
        r35 = r1;
        r16 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1318:0x0b68, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1319:0x0b69, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1320:0x0b6d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1321:0x0b6e, code lost:
    
        r35 = r1;
        r63 = r10;
        r1 = r0;
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1322:0x0b77, code lost:
    
        r18 = r1;
        r67 = r11;
        r13 = r34;
        r22 = r35;
        r10 = r38;
        r11 = r61;
        r6 = r62;
        r9 = r63;
        r7 = r64;
        r1 = r68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1324:0x0b91, code lost:
    
        r35 = r1;
        r63 = r10;
        r36 = r2;
        r1 = r14;
        r16 = r12;
        r12 = 6;
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1326:0x0ba0, code lost:
    
        if ((r7 instanceof g71.u) != false) goto L1327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1327:0x0ba2, code lost:
    
        r12 = (g71.u) r7;
        j71.g.o(4, r2, "uri:" + r84.l() + ", InvalidContentType: \r\n" + j71.e.a(r12.f236536d));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1328:0x0bd0, code lost:
    
        if (r84.g() == 90) goto L1329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1329:0x0bd2, code lost:
    
        r12 = j71.g.i(r12.f236536d);
        r31 = j71.g.f(3, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1330:0x0bde, code lost:
    
        r11 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1331:0x0be0, code lost:
    
        r12 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1332:0x0be1, code lost:
    
        r11 = r12;
        r12 = -99999;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1333:0x0be5, code lost:
    
        r78 = r12;
        r12 = r11;
        r10 = r78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1334:0x0bec, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1335:0x0bed, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1337:0x0bf2, code lost:
    
        if ((r7 instanceof g71.t) != false) goto L1338;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1338:0x0bf4, code lost:
    
        j71.g.o(4, r2, "uri:" + r84.l() + ", InvalidContent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1339:0x0c16, code lost:
    
        if (r84.g() == 90) goto L1340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1340:0x0c18, code lost:
    
        r10 = -99999;
        r8 = j71.g.f(10, -99999);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1341:0x0c21, code lost:
    
        r31 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1342:0x0c24, code lost:
    
        r10 = -99999;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1343:0x0c28, code lost:
    
        r10 = -99999;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1345:0x0c2d, code lost:
    
        if ((r7 instanceof g71.w) != false) goto L1346;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1346:0x0c2f, code lost:
    
        j71.g.o(4, r2, "uri:" + r84.l() + ", MalformedResponse");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1347:0x0c51, code lost:
    
        if (r84.g() == 90) goto L1348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1348:0x0c53, code lost:
    
        r8 = j71.g.f(12, -99999);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1350:0x0c5a, code lost:
    
        r12 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1351:0x0c5b, code lost:
    
        r3 = r84;
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1352:0x0c61, code lost:
    
        r3 = r84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1354:0x0c67, code lost:
    
        if ((r7 instanceof g71.r) != false) goto L1355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1355:0x0c69, code lost:
    
        r3 = r84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1356:0x0c6d, code lost:
    
        r3.s(256);
        j71.g.o(5, r2, "uri:" + r84.l() + " connect to server interrupted");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1358:0x0c8d, code lost:
    
        r3 = r84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1360:0x0c91, code lost:
    
        if ((r7 instanceof g71.s) != false) goto L1361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1362:0x0c95, code lost:
    
        r3.s(256);
        j71.g.o(5, r2, "uri:" + r84.l() + " read interrupted");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1363:0x0cb4, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1364:0x0cb8, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1366:0x0cbe, code lost:
    
        if ((r7 instanceof g71.x) != false) goto L1667;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1367:0x0cc0, code lost:
    
        j71.g.o(5, r2, "uri:" + r84.l() + ", unable to connect server: " + j71.g.g(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1369:0x0ce9, code lost:
    
        if (r84.g() == 90) goto L1370;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1370:0x0ceb, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1372:0x0cef, code lost:
    
        if ((r8 instanceof f71.f) != false) goto L1373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1373:0x0cf1, code lost:
    
        r6 = ((f71.f) r8).g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1374:0x0cfa, code lost:
    
        if ((r6 instanceof g71.n) != false) goto L1375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1375:0x0cfc, code lost:
    
        r6 = ((g71.n) r6).h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1376:0x0d03, code lost:
    
        j71.g.o(4, r2, "write response, cacheDataSource error:" + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1378:0x0d1c, code lost:
    
        if ((r8 instanceof g71.n) != false) goto L1379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1379:0x0d1e, code lost:
    
        r6 = ((g71.n) r8).h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1380:0x0d26, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1381:0x0d27, code lost:
    
        if (r6 == null) goto L1389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1388:0x0d3f, code lost:
    
        r12 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1389:0x0d42, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1390:0x0d43, code lost:
    
        if (r12 == false) goto L1392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1391:0x0d45, code lost:
    
        r6 = 13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1392:0x0d48, code lost:
    
        r6 = (android.net.ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1393:0x0d52, code lost:
    
        if (r6 != null) goto L1394;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1394:0x0d54, code lost:
    
        r6 = r6.getActiveNetworkInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1395:0x0d58, code lost:
    
        if (r6 == null) goto L1399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1399:0x0d61, code lost:
    
        r49 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1400:0x0d63, code lost:
    
        r12 = r49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1401:0x0d66, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1403:0x0d69, code lost:
    
        j71.g.p(5, "PlayerUtils", "isNetworkAvailable cant access ConnectivityManager missing permission?", null);
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1404:0x0d73, code lost:
    
        if (r12 != false) goto L1405;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1405:0x0d75, code lost:
    
        r13 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1406:0x0d77, code lost:
    
        r13 = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1407:0x0d79, code lost:
    
        r6 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1409:0x0d7f, code lost:
    
        r31 = j71.g.f(r6, -99999);
        r12 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1410:0x0d82, code lost:
    
        r67 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1411:0x0d84, code lost:
    
        r12 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1412:0x0d88, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1413:0x0d8c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1414:0x0d8d, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1415:0x0d91, code lost:
    
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1417:0x0d95, code lost:
    
        if ((r7 instanceof g71.q) != false) goto L1418;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1418:0x0d97, code lost:
    
        j71.g.o(5, r2, "uri:" + r84.l() + ", read upstream error1: " + j71.g.g(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1420:0x0dc0, code lost:
    
        if (r84.g() == 90) goto L1651;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1422:0x0dd1, code lost:
    
        if (r7.toString().toLowerCase().contains("unexpected end of stream") == false) goto L1424;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1425:0x0dd8, code lost:
    
        if (r7.getCause() != null) goto L1426;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1427:0x0de0, code lost:
    
        if ((r7.getCause() instanceof java.net.SocketTimeoutException) != false) goto L1428;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1428:0x0de2, code lost:
    
        r12 = 14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1429:0x0de5, code lost:
    
        r12 = 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1431:0x0de7, code lost:
    
        r12 = j71.g.f(r12, -99999);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1432:0x0deb, code lost:
    
        r31 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1433:0x0def, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1436:0x0df3, code lost:
    
        if ((r8 instanceof g71.p) == false) goto L1446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1439:0x0df9, code lost:
    
        j71.g.o(5, r2, "uri:" + r84.l() + ", read upstream error2: " + j71.g.g(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1440:0x0e22, code lost:
    
        if (r84.g() == 90) goto L1441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1441:0x0e24, code lost:
    
        r12 = j71.g.f(1404, -99999);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1443:0x0e2b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1444:0x0e2c, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1445:0x0e2d, code lost:
    
        r12 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1447:0x0e32, code lost:
    
        if ((r7 instanceof java.net.NoRouteToHostException) != false) goto L1448;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1448:0x0e34, code lost:
    
        j71.g.o(5, r2, "uri:" + r84.l() + ", read upstream error3: " + j71.g.g(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1449:0x0e5d, code lost:
    
        if (r84.g() == 90) goto L1450;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1450:0x0e5f, code lost:
    
        r12 = j71.g.f(1, -99999);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1453:0x0e68, code lost:
    
        if ((r7 instanceof java.io.InterruptedIOException) != false) goto L1454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1455:0x0e6c, code lost:
    
        r3.s(256);
        j71.g.o(4, r2, "uri:" + r84.l() + " is interrupted by system");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1456:0x0e8b, code lost:
    
        r67 = r7;
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1458:0x0e99, code lost:
    
        if (r7.getMessage().matches("(?i)^.*((ECONNRESET)|(EPIPE)|(reset)).*$") != false) goto L1459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1459:0x0e9b, code lost:
    
        j71.g.o(5, r2, "response interrupted, client closed connection");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1462:0x0ead, code lost:
    
        if (r7.toString().contains("write byteCount err") != false) goto L1463;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1463:0x0eaf, code lost:
    
        j71.g.o(5, r2, "response interrupted, socket write byteCount err");
     */
    /* JADX WARN: Code restructure failed: missing block: B:1465:0x0eb6, code lost:
    
        j71.g.o(5, r2, "uri:" + r3 + ", error occurred while sending data " + j71.g.g(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:1466:0x0ed5, code lost:
    
        r67 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1468:0x0edd, code lost:
    
        if (r84.t() != false) goto L1636;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1469:0x0edf, code lost:
    
        r84.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1471:0x0ee3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1472:0x0ee4, code lost:
    
        r1 = r0;
        r12 = r67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1473:0x0ee7, code lost:
    
        r18 = r1;
        r67 = r12;
        r13 = r34;
        r10 = r38;
        r11 = r61;
        r6 = r62;
        r9 = r63;
        r7 = r64;
        r1 = r68;
        r3 = r69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1474:0x0eff, code lost:
    
        j71.g.o(4, r2, r63 + r34 + r64 + r4 + r61 + r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1475:0x0f23, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1476:0x0f26, code lost:
    
        r4 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1477:0x0f28, code lost:
    
        r4 = 5;
        j71.g.o(5, r2, r62);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1478:0x0f2e, code lost:
    
        if (r67 == null) goto L1642;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1479:0x0f30, code lost:
    
        r81.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:1481:0x0f34, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1482:0x0f35, code lost:
    
        j71.g.p(r4, r2, r38, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:1483:0x0f3b, code lost:
    
        if (r33 != null) goto L1484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1488:0x0f49, code lost:
    
        j71.g.o(4, r2, r69 + r33.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:1489:0x0f6f, code lost:
    
        if (r33.o().startsWith(e71.a.a().d()) != false) goto L1490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1492:0x0f77, code lost:
    
        j71.g.o(5, r2, r68 + r33.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:1493:0x0f8d, code lost:
    
        r4 = r31;
        r6 = r67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1547:0x107a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1548:0x107b, code lost:
    
        r13 = r34;
        r10 = r38;
        r11 = r61;
        r6 = r62;
        r9 = r63;
        r7 = r64;
        r1 = r68;
        r3 = r69;
        r18 = r0;
        r16 = r67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1549:0x1092, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1550:0x1093, code lost:
    
        r16 = r7;
        r13 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1551:0x1099, code lost:
    
        r10 = r38;
        r11 = r61;
        r6 = r62;
        r9 = r63;
        r7 = r64;
        r1 = r68;
        r3 = r69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1552:0x10a8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1553:0x10a9, code lost:
    
        r16 = r7;
        r13 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1554:0x10b0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1555:0x10b1, code lost:
    
        r16 = r7;
        r13 = r34;
        r8 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1558:0x10cd, code lost:
    
        r18 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1559:0x10cf, code lost:
    
        r67 = r16;
     */
    /* JADX WARN: Removed duplicated region for block: B:1049:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x04e0 A[Catch: Exception -> 0x045f, all -> 0x04d3, IOException -> 0x04d5, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x045f, blocks: (B:1012:0x03d7, B:1020:0x03fb, B:1024:0x0405, B:1026:0x0409, B:1031:0x0418, B:1033:0x041c, B:1034:0x041e, B:1036:0x0426, B:1039:0x042f, B:1040:0x0438, B:1041:0x0439, B:1051:0x047f, B:1027:0x0411, B:1073:0x04c8, B:1082:0x04e0), top: B:1593:0x03d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:1221:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:1314:0x0b59  */
    /* JADX WARN: Removed duplicated region for block: B:1324:0x0b91  */
    /* JADX WARN: Removed duplicated region for block: B:1382:0x0d29 A[Catch: all -> 0x0d66, TryCatch #56 {all -> 0x0d66, blocks: (B:1371:0x0ced, B:1373:0x0cf1, B:1375:0x0cfc, B:1382:0x0d29, B:1384:0x0d2d, B:1386:0x0d33, B:1408:0x0d7a, B:1392:0x0d48, B:1394:0x0d54, B:1396:0x0d5a, B:1403:0x0d69, B:1376:0x0d03, B:1377:0x0d1a, B:1379:0x0d1e), top: B:1640:0x0ced }] */
    /* JADX WARN: Removed duplicated region for block: B:1389:0x0d42  */
    /* JADX WARN: Removed duplicated region for block: B:1391:0x0d45  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x0d48 A[Catch: all -> 0x0d66, TryCatch #56 {all -> 0x0d66, blocks: (B:1371:0x0ced, B:1373:0x0cf1, B:1375:0x0cfc, B:1382:0x0d29, B:1384:0x0d2d, B:1386:0x0d33, B:1408:0x0d7a, B:1392:0x0d48, B:1394:0x0d54, B:1396:0x0d5a, B:1403:0x0d69, B:1376:0x0d03, B:1377:0x0d1a, B:1379:0x0d1e), top: B:1640:0x0ced }] */
    /* JADX WARN: Removed duplicated region for block: B:1429:0x0de5  */
    /* JADX WARN: Removed duplicated region for block: B:1484:0x0f3d  */
    /* JADX WARN: Removed duplicated region for block: B:1496:0x0f9a  */
    /* JADX WARN: Removed duplicated region for block: B:1497:0x0f9e  */
    /* JADX WARN: Removed duplicated region for block: B:1501:0x0fc3  */
    /* JADX WARN: Removed duplicated region for block: B:1503:0x0fca  */
    /* JADX WARN: Removed duplicated region for block: B:1535:0x101c  */
    /* JADX WARN: Removed duplicated region for block: B:1544:0x106e  */
    /* JADX WARN: Removed duplicated region for block: B:1571:0x1105  */
    /* JADX WARN: Removed duplicated region for block: B:1604:0x10fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1606:0x093d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1627:0x0b23 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1636:0x0edf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1642:0x0f30 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1644:0x03a8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1649:0x0a35 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1710:0x04be A[EDGE_INSN: B:1710:0x04be->B:1070:0x04be BREAK  A[LOOP:1: B:1691:0x03a0->B:1052:0x0489], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1715:? A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:959:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:983:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:986:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x0340  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(java.net.Socket r81, java.lang.String r82, java.io.OutputStream r83, h71.s r84, java.io.InputStream r85) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 4434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h71.r.d(java.net.Socket, java.lang.String, java.io.OutputStream, h71.s, java.io.InputStream):void");
    }
}
