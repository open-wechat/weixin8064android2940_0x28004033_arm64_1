package wm4;

import android.content.res.AssetManager;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class a3 {

    /* renamed from: a */
    public static final a3 f393682a;

    /* renamed from: b */
    public static final String f393683b;

    /* renamed from: c */
    public static final String f393684c;

    /* renamed from: d */
    public static final String f393685d;

    /* renamed from: e */
    public static final String f393686e;

    /* renamed from: f */
    public static final String f393687f;

    /* renamed from: g */
    public static final String f393688g;

    /* renamed from: h */
    public static final String f393689h;

    /* renamed from: i */
    public static final String f393690i;

    /* renamed from: j */
    public static final String f393691j;

    /* renamed from: k */
    public static final String f393692k;

    /* renamed from: l */
    public static final c3 f393693l;

    /* renamed from: m */
    public static final String f393694m;

    static {
        a3 a3Var = new a3();
        f393682a = a3Var;
        f393683b = vj0.b.h();
        String str = vj0.b.h() + "xlab";
        f393684c = str;
        f393685d = "Models";
        f393686e = str + "/Models";
        f393687f = "Makeup";
        f393688g = str + "/Makeup";
        f393689h = "LutFilters";
        f393690i = "settings";
        f393691j = str + "/settings";
        f393692k = "ImageLabel81V1.0.0.21.xnet";
        c3 c3Var = new c3();
        f393693l = c3Var;
        String str2 = "assets:///xlab/Models";
        f393694m = str2;
        bq.b.f17317a.a(str2 + "/ModelListConfig.xml", c3Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisFileUtil", "init assets config: " + c3Var.f393714c + ", " + c3Var.f393713b, null);
        int i16 = c3Var.f393713b;
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        if (!(i16 == qa5.i.f334114a)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeVisFileUtil", "assets list config is invalid", null);
        }
        a3Var.a();
    }

    public final void a() {
        if (c()) {
            return;
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).getClass();
        byte[] bArr = com.tencent.mm.plugin.expansions.i0.f94206a;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets();
        kotlin.jvm.internal.o.f(assets, "getAssets(...)");
        e(assets);
    }

    public final boolean b(AssetManager assetManager, String str, String str2) throws Throwable {
        String[] list;
        try {
            list = assetManager.list(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WeVisFileUtil", e16, "checkFileMd5Match", new Object[0]);
        }
        if (list == null) {
            return true;
        }
        if (list.length == 0) {
            String strQ = w6.q("assets:///" + str);
            String strQ2 = w6.q(str2);
            if (kotlin.jvm.internal.o.b(strQ, strQ2)) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisFileUtil", "checkFileMd5Match: " + str + " is " + strQ + "; " + str2 + " is " + strQ2, null);
            d(assetManager, str, str2);
            return false;
        }
        w6.v(str2);
        for (String str3 : list) {
            f393682a.b(assetManager, str + '/' + str3, str2 + '/' + str3);
        }
        return false;
    }

    public final boolean c() throws Throwable {
        String strN;
        String str = f393684c + "/version.txt";
        if (w6.k(str)) {
            try {
                strN = w6.N(str);
            } catch (IOException unused) {
            }
        } else {
            strN = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisFileUtil", "checkVersionMatch: " + strN + ", fb5f779e45d341d5eca67abcf0c96c37", null);
        kotlin.jvm.internal.o.d(strN);
        return kotlin.jvm.internal.o.b("fb5f779e45d341d5eca67abcf0c96c37", strN);
    }

    public final void d(AssetManager assets, String assetsPath, String localPath) throws IOException {
        kotlin.jvm.internal.o.g(assets, "assets");
        kotlin.jvm.internal.o.g(assetsPath, "assetsPath");
        kotlin.jvm.internal.o.g(localPath, "localPath");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisFileUtil", "copyAssets: " + assetsPath + "; " + localPath, null);
        try {
            String[] list = assets.list(assetsPath);
            if (list == null) {
                return;
            }
            if (!(list.length == 0)) {
                w6.v(localPath);
                for (String str : list) {
                    f393682a.d(assets, assetsPath + '/' + str, localPath + '/' + str);
                }
                return;
            }
            InputStream inputStreamOpen = assets.open(assetsPath);
            try {
                OutputStream outputStreamL = w6.L(localPath, false);
                try {
                    kotlin.jvm.internal.o.d(inputStreamOpen);
                    kotlin.jvm.internal.o.d(outputStreamL);
                    ai5.a.b(inputStreamOpen, outputStreamL, 0, 2, null);
                    ai5.b.a(outputStreamL, null);
                    ai5.b.a(inputStreamOpen, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WeVisFileUtil", e16, "copyAssets", new Object[0]);
        }
    }

    public final void e(AssetManager assets) throws IOException {
        kotlin.jvm.internal.o.g(assets, "assets");
        StringBuilder sb6 = new StringBuilder("xlab/");
        String str = f393687f;
        sb6.append(str);
        String string = sb6.toString();
        StringBuilder sb7 = new StringBuilder();
        String str2 = f393684c;
        sb7.append(str2);
        sb7.append('/');
        sb7.append(str);
        d(assets, string, sb7.toString());
        StringBuilder sb8 = new StringBuilder("xlab/");
        String str3 = f393689h;
        sb8.append(str3);
        d(assets, sb8.toString(), str2 + '/' + str3);
        StringBuilder sb9 = new StringBuilder("xlab/");
        String str4 = f393690i;
        sb9.append(str4);
        d(assets, sb9.toString(), str2 + '/' + str4);
        StringBuilder sb10 = new StringBuilder("xlab/");
        String str5 = f393685d;
        sb10.append(str5);
        d(assets, sb10.toString(), str2 + '/' + str5);
        StringBuilder sb11 = new StringBuilder();
        sb11.append(str2);
        sb11.append("/version.txt");
        String string2 = sb11.toString();
        byte[] bytes = "fb5f779e45d341d5eca67abcf0c96c37".getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        w6.T(string2, bytes, 0, bytes.length);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            ah0.v.K("XLabFileUtil_checkFile", true, z2.f393981d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wm4.a3.f(java.lang.String):java.lang.String");
    }

    public final String g(String key) {
        Object next;
        String str;
        Object next2;
        kotlin.jvm.internal.o.g(key, "key");
        p3 p3Var = p3.f393888a;
        LinkedList linkedList = p3.f393889b;
        synchronized (linkedList) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (kotlin.jvm.internal.o.b(((q3) next).f393905a, key)) {
                    break;
                }
            }
            q3 q3Var = (q3) next;
            str = q3Var != null ? q3Var.f393908d : null;
        }
        if (str != null) {
            return str;
        }
        Iterator it5 = f393693l.f393715d.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (kotlin.jvm.internal.o.b(((b3) next2).f393706b, key)) {
                break;
            }
        }
        b3 b3Var = (b3) next2;
        if (b3Var != null) {
            return b3Var.f393708d;
        }
        return null;
    }
}
