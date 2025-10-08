package uk1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.g0;
import com.tencent.mm.plugin.brandservice.ui.timeline.preload.v1;
import com.tencent.mm.sdk.platformtools.b4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.jvm.internal.o;
import oh5.n;
import ph5.n0;
import wk5.i0;
import wq4.k96;
import wq4.l96;
import wq4.m96;
import wq4.uz;

/* loaded from: classes6.dex */
public final class l {

    /* renamed from: a */
    public static final l f373586a = new l();

    /* renamed from: b */
    public static final String f373587b;

    /* renamed from: c */
    public static final String f373588c;

    /* renamed from: d */
    public static final oh5.g f373589d;

    /* renamed from: e */
    public static final int f373590e;

    /* renamed from: f */
    public static final ConcurrentHashMap f373591f;

    /* renamed from: g */
    public static final ArrayList f373592g;

    /* renamed from: h */
    public static final oh5.g f373593h;

    /* renamed from: i */
    public static final oh5.g f373594i;

    static {
        String str = tj4.a.f365058a;
        f373587b = str;
        f373588c = str;
        f373589d = oh5.h.a(c.f373572d);
        f373590e = CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
        f373591f = new ConcurrentHashMap();
        f373592g = new ArrayList();
        for (int i16 = 0; i16 < 3; i16++) {
            String str2 = "_webview_tmpl_cache_slot_" + i16;
            r4 r4VarH = r4.H(str2);
            long jT = r4VarH.T();
            if (jT > 0) {
                String[] strArrB = r4VarH.b();
                boolean z16 = true;
                if (strArrB != null) {
                    if (!(strArrB.length == 0)) {
                        z16 = false;
                    }
                }
                if (!z16) {
                    r4VarH.d();
                    m2.j("MicroMsg.Preload.TmplInfoManager", "clear " + str2 + " totalSize:" + jT, null);
                }
            }
        }
        f373593h = oh5.h.a(k.f373585d);
        f373594i = oh5.h.a(d.f373573d);
    }

    public static final void a(LinkedList linkedList, int i16, String str) {
        tj4.a.a(0);
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f373592g.add(Integer.valueOf(((uz) it.next()).f412107d));
        }
        m2.j("MicroMsg.Preload.TmplInfoManager", "checkTmplInner", null);
        new a(linkedList, i16, str).j().K(new e(linkedList, i16));
    }

    public static final void b() {
        v1.g().clear();
        w6.g(i(), true);
        w6.f(vj0.b.e() + "/jscache/");
    }

    public static final m96 c(int i16) {
        l96 l96VarJ = j(f373586a, i16, null, 2, null);
        if (!v1.j(l96VarJ)) {
            m2.e("MicroMsg.Preload.TmplInfoManager", "[createTmplParams]type:" + i16 + " localTmplInfo is null", null);
            tj4.a.a(100);
            return null;
        }
        String strB = v1.b(l96VarJ);
        if (!v1.h(strB)) {
            m2.e("MicroMsg.Preload.TmplInfoManager", "[createTmplParams]filePath:" + strB + " is null", null);
            int i17 = l96VarJ.f403877i;
            if (i17 > 0) {
                tj4.a.b(i17, 100, 1, true);
            }
            return null;
        }
        m96 m96Var = new m96();
        m96Var.f404783d = i16;
        m96Var.f404784e = l96VarJ.f403873e;
        m96Var.f404787h = l96VarJ.f403875g;
        m96Var.f404786g = strB;
        StringBuilder sb6 = new StringBuilder();
        String str = f373587b;
        sb6.append(str);
        sb6.append(i16);
        sb6.append('_');
        sb6.append(l96VarJ.f403880o);
        sb6.append(".html");
        String str2 = f373588c;
        sb6.append(o.b(str2, str) ? "" : "?prefix=" + URLEncoder.encode(str2));
        m96Var.f404785f = sb6.toString();
        m96Var.f404792p = l96VarJ.f403874f;
        m96Var.f404791o = l96VarJ.f403877i;
        m96Var.f404790n = v1.g().getLong("_tmpl_download_time_" + l96VarJ.f403872d, 0L);
        m96Var.f404788i = l96VarJ.f403880o;
        LinkedList<k96> HttpHeaderList = l96VarJ.f403878m;
        o.f(HttpHeaderList, "HttpHeaderList");
        StringBuilder sb7 = new StringBuilder();
        for (k96 k96Var : HttpHeaderList) {
            sb7.append("\n" + k96Var.f402995d + ':' + k96Var.f402996e);
        }
        m96Var.f404789m = sb7.toString();
        return m96Var;
    }

    public static final l96 f(int i16) {
        l96 l96Var = new l96();
        String string = v1.g().getString("_tmpl_info_latest_responsed_-" + i16, null);
        if (string != null) {
            f373586a.l(l96Var, i16, string);
        }
        return l96Var;
    }

    public static final LinkedList h(boolean z16) {
        ConcurrentHashMap concurrentHashMap;
        long jLongValue;
        boolean zB;
        LinkedList linkedList = new LinkedList();
        l lVar = f373586a;
        Integer[] numArr = (Integer[]) ((n) f373589d).getValue();
        ArrayList arrayList = new ArrayList();
        int length = numArr.length;
        int i16 = 0;
        while (true) {
            concurrentHashMap = f373591f;
            boolean z17 = true;
            if (i16 >= length) {
                break;
            }
            Integer num = numArr[i16];
            int iIntValue = num.intValue();
            if (!z16) {
                if (g0.a().getBoolean("preload_tmpl_always_check_tmpl_ver", false)) {
                    zB = true;
                } else {
                    if (concurrentHashMap.containsKey(Integer.valueOf(iIntValue))) {
                        Object obj = concurrentHashMap.get(Integer.valueOf(iIntValue));
                        o.d(obj);
                        jLongValue = ((Number) obj).longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (f373592g.contains(Integer.valueOf(iIntValue))) {
                        m2.j("MicroMsg.Preload.TmplInfoManager", "[checkTmplVer] %d already check", Integer.valueOf(iIntValue));
                        zB = false;
                    } else {
                        zB = b4.b(jLongValue, v1.g().getLong("_check_time_colddown", f373590e));
                    }
                }
                if (!zB) {
                    z17 = false;
                }
            }
            if (z17) {
                arrayList.add(num);
            }
            i16++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue2 = ((Number) it.next()).intValue();
            concurrentHashMap.put(Integer.valueOf(iIntValue2), Long.valueOf(System.currentTimeMillis()));
            uz uzVar = new uz();
            uzVar.f412107d = iIntValue2;
            uzVar.f412110g = ((Number) ((n) v1.f89085a).getValue()).longValue();
            linkedList.add(uzVar);
            ArrayList arrayList2 = null;
            l96 l96VarJ = j(lVar, iIntValue2, null, 2, null);
            if (v1.j(l96VarJ)) {
                if (v1.i(v1.a(l96VarJ))) {
                    uzVar.f412109f = l96VarJ.f403880o;
                }
                Set stringSet = v1.g().getStringSet(v1.f(l96VarJ), null);
                if (stringSet != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj2 : stringSet) {
                        String str = (String) obj2;
                        l96 l96Var = new l96();
                        o.d(str);
                        lVar.l(l96Var, iIntValue2, str);
                        if (lVar.n(l96Var, l96VarJ)) {
                            arrayList2.add(obj2);
                        }
                    }
                }
                if (!(arrayList2 == null || arrayList2.isEmpty())) {
                    uzVar.f412108e.addAll(arrayList2);
                }
            }
        }
        return linkedList;
    }

    public static final String i() {
        String strConcat = vj0.b.e() + "webview_tmpl/";
        if (g0.a().getBoolean("preload_save_type", false)) {
            strConcat = vj0.b.D();
            o.f(strConcat, "DATAROOT_SDCARD_PATH(...)");
        }
        if (!i0.m(strConcat, "/", false, 2, null)) {
            strConcat = strConcat.concat("/");
        }
        String str = strConcat + "tmpls/";
        w6.v(str);
        return str;
    }

    public static l96 j(l lVar, int i16, String str, int i17, Object obj) {
        l96 l96Var;
        if ((i17 & 2) != 0) {
            str = "";
        }
        lVar.getClass();
        l96 l96VarF = f(i16);
        if (v1.j(l96VarF)) {
            if (v1.i(v1.a(l96VarF)) && !o.b(l96VarF.f403880o, str)) {
                return l96VarF;
            }
            String string = v1.g().getString(v1.c(l96VarF), null);
            l lVar2 = f373586a;
            if (string != null) {
                l96Var = new l96();
                lVar2.l(l96Var, i16, string);
                if (!v1.j(l96Var) || b4.a(v1.g().getLong(v1.d(l96Var), 0L), 3600000) || !v1.i(v1.a(l96Var)) || o.b(l96Var.f403880o, str)) {
                }
                return l96Var;
            }
            Set stringSet = v1.g().getStringSet(v1.f(l96VarF), null);
            if (stringSet != null) {
                for (String str2 : n0.C0(stringSet)) {
                    if (!o.b(str2, str)) {
                        l96Var = new l96();
                        o.d(str2);
                        lVar2.l(l96Var, i16, str2);
                        if (lVar2.n(l96Var, l96VarF)) {
                            return l96Var;
                        }
                    }
                }
            }
        }
        return new l96();
    }

    public final String d(l96 l96Var) {
        return "Type:" + l96Var.f403872d + " Version:" + l96Var.f403873e + " CdnUrl:" + l96Var.f403874f + " Md5:" + l96Var.f403875g;
    }

    public final b e(int i16, String str, Map map, String str2) throws IOException {
        HttpURLConnection httpURLConnection;
        b bVar = new b();
        r6 r6Var = new r6(z7.a(str2));
        if (r6Var.m()) {
            r6Var.l();
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            o.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        } catch (FileNotFoundException e16) {
            m2.n("MicroMsg.Preload.TmplInfoManager", e16, "not found file:" + str2 + " \nurl:" + str, new Object[0]);
            bVar.f373571e = e16;
            tj4.a.b(i16, 7, 1, true);
            if (r6Var.m()) {
                r6Var.l();
            }
        } catch (IOException e17) {
            m2.n("MicroMsg.Preload.TmplInfoManager", e17, "download file:" + str2 + " \nurl:" + str, new Object[0]);
            bVar.f373571e = e17;
            tj4.a.b(i16, 7, 1, true);
            if (r6Var.m()) {
                r6Var.l();
            }
        }
        try {
            httpURLConnection.setRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.setRequestProperty("Cache-Control", "no-store");
            httpURLConnection.setDefaultUseCaches(false);
            if (map != null && (!map.isEmpty())) {
                m2.j("MicroMsg.Preload.TmplInfoManager", "headers.size:%d", Integer.valueOf(map.size()));
                for (String str3 : map.keySet()) {
                    httpURLConnection.setRequestProperty(str3, (String) map.get(str3));
                }
            }
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setConnectTimeout(3000);
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                r6Var.k();
                byte[] bArr = new byte[8192];
                InputStream inputStream = httpURLConnection.getInputStream();
                OutputStream outputStreamI = w6.I(r6Var);
                while (true) {
                    try {
                        int i17 = inputStream.read(bArr);
                        if (i17 == -1) {
                            break;
                        }
                        outputStreamI.write(bArr, 0, i17);
                    } finally {
                    }
                }
                ai5.b.a(outputStreamI, null);
                bVar.f373567a = true;
                bVar.f373568b = httpURLConnection.getHeaderField("X-WECHAT-MPBASEFULLVERSION");
                bVar.f373569c = httpURLConnection.getHeaderField("X-WECHAT-MPPATCHMD5");
                String headerField = httpURLConnection.getHeaderField("X-WECHAT-MPCONTROLFLAG");
                bVar.f373570d = ((headerField == null || wk5.n0.K(headerField)) || o.b("0", headerField)) ? false : true;
            } else {
                m2.e("MicroMsg.Preload.TmplInfoManager", "Server return code:" + responseCode, null);
                if (responseCode > 500) {
                    tj4.a.b(i16, 11, 1, true);
                } else if (responseCode > 400) {
                    tj4.a.b(i16, 10, 1, true);
                }
            }
            return bVar;
        } finally {
        }
    }

    public final String g() {
        String str = "";
        for (Integer num : (Integer[]) ((n) f373589d).getValue()) {
            int iIntValue = num.intValue();
            str = str + iIntValue + ':' + f(iIntValue).f403873e + '\n';
        }
        return str;
    }

    public final void k(m96 tmplParams, boolean z16) {
        o.g(tmplParams, "tmplParams");
        String str = "_tmpl_info_inject_fail_-" + tmplParams.f404783d + '-' + tmplParams.f404788i;
        if (z16) {
            v1.g().R(str);
            return;
        }
        int i16 = v1.g().getInt(str, 0) + 1;
        v1.g().putInt(str, i16);
        m2.e("MicroMsg.Preload.TmplInfoManager", "store tmpl inject fail:" + tmplParams.f404783d + ',' + tmplParams.f404788i + ',' + i16, null);
        if (i16 > 2) {
            tj4.a.a(219);
            m2.e("MicroMsg.Preload.TmplInfoManager", "clear tmpl for too many inject fail:" + tmplParams.f404783d + ',' + tmplParams.f404788i + ',' + i16, null);
        }
    }

    public final l96 l(l96 l96Var, int i16, String str) {
        l96Var.f403872d = i16;
        l96Var.f403880o = str;
        byte[] bArrJ = v1.g().j(v1.e(l96Var));
        if (!(bArrJ == null || bArrJ.length == 0)) {
            try {
                l96Var.parseFrom(bArrJ);
            } catch (Throwable th6) {
                m2.n("MicroMsg.Preload.TmplInfoManager", th6, "decode TmplInfo:" + i16 + ", " + str, new Object[0]);
            }
        }
        return l96Var;
    }

    public final boolean m(String str, String str2) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        ZipFile zipFile = new ZipFile(str);
        try {
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            byte[] bArr = new byte[1024];
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                String name = zipEntryNextElement.getName();
                o.d(name);
                if (wk5.n0.I(name, "../", 0, false, 6, null) != -1) {
                    m2.e("MicroMsg.Preload.TmplInfoManager", "skip unzip break through file:%s", name);
                } else {
                    r6 r6Var = new r6(str2 + name);
                    String strQ = r6Var.q();
                    o.d(strQ);
                    z7 z7VarA = z7.a(strQ);
                    String str3 = z7VarA.f199965f;
                    if (str3 != null) {
                        String strK = e8.k(str3, false, false);
                        if (!str3.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                        z2 z2VarO2 = a3.f199467a.o(z7VarA, z2VarO);
                        if (z2VarO2.a()) {
                            z2VarO2.f199952a.t(z2VarO2.f199953b);
                        }
                    }
                    if (!zipEntryNextElement.isDirectory()) {
                        if (!r6Var.m()) {
                            r6Var.k();
                        }
                        InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
                        try {
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(w6.I(r6Var));
                            while (true) {
                                try {
                                    int i16 = inputStream.read(bArr);
                                    if (i16 <= 0) {
                                        break;
                                    }
                                    bufferedOutputStream.write(bArr, 0, i16);
                                } finally {
                                }
                            }
                            bufferedOutputStream.flush();
                            ai5.b.a(bufferedOutputStream, null);
                            ai5.b.a(inputStream, null);
                        } finally {
                        }
                    } else if (!r6Var.m()) {
                        r6Var.H();
                    }
                }
            }
            ai5.b.a(zipFile, null);
            return true;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(wq4.l96 r10, wq4.l96 r11) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk1.l.n(wq4.l96, wq4.l96):boolean");
    }

    public final boolean o(String str, r6 r6Var) throws Throwable {
        String strQ = w6.q(r6Var.t());
        if (!x8.K0(str) && o.b(str, strQ)) {
            return true;
        }
        m2.e("MicroMsg.Preload.TmplInfoManager", "checkTmpl MD5 not match md5=" + str + ", fileMd5=" + strQ + ", filePath=" + r6Var.o() + ", fileSize=" + r6Var.z(), null);
        return false;
    }
}
