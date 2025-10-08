package com.tencent.mm.plugin.appbrand.jsapi.video;

import android.net.Uri;
import android.os.SystemClock;
import aw.e;
import bv4.n0;
import c71.d1;
import com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.f;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import ip.d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import vj0.b;
import xn1.c;
import zv.a;

/* loaded from: classes8.dex */
public class AppBrandVideoDownLoadMgr {

    /* renamed from: a */
    public static final String f78603a;

    /* renamed from: b */
    public static final HashMap f78604b = new HashMap();

    /* renamed from: c */
    public static final Map f78605c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final AppBrandVideoDownLoadMgr f78606d;

    /* renamed from: e */
    public static final d f78607e;

    static {
        c cVar;
        f78606d = null;
        f78607e = null;
        f78606d = new AppBrandVideoDownLoadMgr();
        String strD = b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        f78603a = strD + "wagamefiles/";
        ((a) ((e) n0.c(e.class))).getClass();
        synchronized (c.class) {
            if (c.f425457c == null) {
                c.f425457c = new c();
            }
            qn1.d.e();
            cVar = c.f425457c;
        }
        StringBuilder sb6 = new StringBuilder("XWalkLib SetFileDownloaderProxy:");
        sb6.append(cVar == null);
        m2.j("WXFileDownloaderBridge", sb6.toString(), null);
        d.f271788b = cVar;
        d dVar = new d();
        f78607e = dVar;
        dVar.f271789a = new c71.b();
    }

    private String genAdFileExist(String str, c71.a aVar) throws Throwable {
        String str2;
        if (x8.K0(str) || x8.K0(aVar.f19919a)) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad genAdFileExist error source or videoUrl = %s", aVar.f19919a);
            return null;
        }
        String strD = d(aVar.f19919a);
        if (x8.K0(strD)) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad genAdFileExist error urlFileMd5 = %s or videoUrl = %s", strD, aVar.f19919a);
            return null;
        }
        HashMap map = f78604b;
        synchronized (map) {
            str2 = map.containsKey(strD) ? (String) map.get(strD) : null;
        }
        if (!x8.K0(str2)) {
            return "downloading";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f78603a + str + "/");
        sb6.append(strD);
        sb6.append(".gad");
        String string = sb6.toString();
        z7 z7VarA = z7.a(string);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strQ = w6.q(z7VarA.toString());
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) || (!strD.startsWith("unverify") && (strQ == null || !strQ.equalsIgnoreCase(strD)))) {
            return null;
        }
        aVar.f19921c = 0L;
        aVar.f19922d = fl.a.DownLoaded;
        return string;
    }

    private String genAdFilePath(String str, c71.a aVar) {
        String str2;
        if (x8.K0(str) || x8.K0(aVar.f19919a)) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad genAdFilePath error source or videoUrl = %s", aVar.f19919a);
            return null;
        }
        String strD = d(aVar.f19919a);
        if (x8.K0(strD)) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad genAdFilePath error urlFileMd5 = %s or videoUrl = %s", strD, aVar.f19919a);
            return null;
        }
        HashMap map = f78604b;
        synchronized (map) {
            str2 = map.containsKey(strD) ? (String) map.get(strD) : null;
        }
        if (!x8.K0(str2)) {
            return null;
        }
        aVar.f19920b = SystemClock.elapsedRealtime();
        aVar.f19922d = fl.a.DownLoading;
        StringBuilder sb6 = new StringBuilder();
        String str3 = f78603a + str + "/";
        w6.v(str3);
        try {
            w6.e(str3 + ".nomedia");
        } catch (Exception unused) {
        }
        sb6.append(str3);
        sb6.append(strD);
        sb6.append(".gad");
        String string = sb6.toString();
        HashMap map2 = f78604b;
        synchronized (map2) {
            map2.put(strD, string);
        }
        return string;
    }

    public String a(String str) throws Throwable {
        c71.a aVar = new c71.a();
        aVar.f19919a = str;
        aVar.f19923e = null;
        String strGenAdFileExist = genAdFileExist("gamead", aVar);
        if (x8.K0(strGenAdFileExist) || strGenAdFileExist.equalsIgnoreCase("downloading")) {
            return null;
        }
        return strGenAdFileExist;
    }

    public int b(String str, d1 d1Var) throws Throwable {
        if (str == null || x8.K0(str) || d1Var == null) {
            m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad genPreLoad illegal url or preLoadCallback", null);
            return -1;
        }
        c71.a aVar = new c71.a();
        aVar.f19919a = str;
        aVar.f19923e = d1Var;
        m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad genPreLoad  videoUrl = %s, preLoadVideoStat = %s", str, str);
        String strGenAdFileExist = genAdFileExist("gamead", aVar);
        boolean zK0 = x8.K0(strGenAdFileExist);
        Map map = f78605c;
        if (zK0) {
            String strGenAdFilePath = genAdFilePath("gamead", aVar);
            if (x8.K0(strGenAdFilePath)) {
                return -4;
            }
            String str2 = aVar.f19919a;
            d dVar = f78607e;
            dVar.getClass();
            ip.a aVar2 = d.f271788b;
            int iA = aVar2 != null ? aVar2.a(str2, strGenAdFilePath, 0, dVar) : -1;
            m2.j("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", "leonlad downloadVideo path=%s, ret=%d", strGenAdFilePath, Integer.valueOf(iA));
            if (iA != 0) {
                return -3;
            }
            ((ConcurrentHashMap) map).put(aVar.f19919a, aVar);
        } else {
            if (strGenAdFileExist.equalsIgnoreCase("downloading")) {
                return -2;
            }
            ((ConcurrentHashMap) map).put(aVar.f19919a, aVar);
            c(aVar.f19919a, true);
            ((f) aVar.f19923e).a(aVar.f19919a, strGenAdFileExist);
        }
        return 0;
    }

    public final void c(String str, boolean z16) {
        if (x8.K0(str)) {
            return;
        }
        String strD = d(str);
        HashMap map = f78604b;
        synchronized (map) {
            if (map.containsKey(strD)) {
                map.remove(strD);
            }
        }
        c71.a aVar = (c71.a) ((ConcurrentHashMap) f78605c).get(str);
        if (aVar != null) {
            if (aVar.f19919a.equalsIgnoreCase(str)) {
                long j16 = aVar.f19920b;
                if (j16 > 0) {
                    aVar.f19921c = SystemClock.elapsedRealtime() - j16;
                }
            }
            if (z16) {
                aVar.f19922d = fl.a.DownLoaded;
            } else {
                aVar.f19922d = fl.a.DownLoadFail;
            }
        }
    }

    public final String d(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (uri.getHost().equalsIgnoreCase("wxsnsdy.wxs.qq.com")) {
                str = uri.getQueryParameter("m");
            } else {
                StringBuilder sb6 = new StringBuilder("unverify");
                char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
                sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
                str = sb6.toString();
            }
            return str;
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.AppBrandVideoDownLoadMgr", e16, "leonlad:getUrlFileMd5 failed videoUrl:%s", str);
            return null;
        }
    }
}
