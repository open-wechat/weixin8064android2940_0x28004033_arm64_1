package ou0;

import bv4.n0;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;
import rw.r;

/* loaded from: classes10.dex */
public class j {

    /* renamed from: b */
    public static final String f322472b;

    /* renamed from: c */
    public static final String f322473c;

    /* renamed from: d */
    public static final String f322474d;

    /* renamed from: e */
    public static j f322475e;

    /* renamed from: a */
    public boolean f322476a = false;

    static {
        String str = vj0.b.h() + "fonts/";
        f322472b = str + "temp/";
        f322473c = str + "WXkatonglemiao.ttf";
        f322474d = str + "WXxiari.ttf";
    }

    public static j b() {
        synchronized (j.class) {
            if (f322475e == null) {
                j jVar = new j();
                f322475e = jVar;
                jVar.c();
            }
        }
        return f322475e;
    }

    public boolean a() {
        if (w6.k(f322473c) && w6.k(f322474d)) {
            m2.j("MicroMsg.FontResLogic", "font file exist", null);
            this.f322476a = true;
        } else {
            this.f322476a = false;
        }
        return this.f322476a;
    }

    public final void c() {
        m2.j("MicroMsg.FontResLogic", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        if (a()) {
            g0.INSTANCE.z(933L, 4L);
            return;
        }
        g0 g0Var = g0.INSTANCE;
        g0Var.z(933L, 5L);
        String strFa = ((qw.a) ((r) n0.c(r.class))).fa(57, 1);
        if (w6.k(strFa)) {
            g0Var.z(933L, 6L);
            m2.j("MicroMsg.FontResLogic", "cache file exist %s", strFa);
            d(strFa, 57, 1, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8 A[Catch: all -> 0x013d, TRY_ENTER, TryCatch #2 {, blocks: (B:52:0x0001, B:54:0x0013, B:65:0x008e, B:71:0x00ac, B:82:0x00d8, B:84:0x00ff, B:83:0x00e3, B:89:0x012b, B:90:0x013a, B:88:0x011b, B:57:0x0033, B:59:0x004a, B:62:0x007f, B:64:0x0087, B:68:0x009d, B:70:0x00a5, B:74:0x00bb, B:76:0x00c9, B:87:0x0104), top: B:97:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e3 A[Catch: all -> 0x013d, TryCatch #2 {, blocks: (B:52:0x0001, B:54:0x0013, B:65:0x008e, B:71:0x00ac, B:82:0x00d8, B:84:0x00ff, B:83:0x00e3, B:89:0x012b, B:90:0x013a, B:88:0x011b, B:57:0x0033, B:59:0x004a, B:62:0x007f, B:64:0x0087, B:68:0x009d, B:70:0x00a5, B:74:0x00bb, B:76:0x00c9, B:87:0x0104), top: B:97:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void d(java.lang.String r10, int r11, int r12, int r13) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ou0.j.d(java.lang.String, int, int, int):void");
    }

    public final boolean e(JSONObject jSONObject, String str) throws Throwable {
        String strOptString = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        String strOptString2 = jSONObject.optString("md5");
        String str2 = f322472b + strOptString;
        String strB = yj.k.b(str2);
        if (x8.K0(strB) || !strB.equalsIgnoreCase(strOptString2)) {
            m2.e("MicroMsg.FontResLogic", "download %s not match! %s %s", strOptString, strB, strOptString2);
            return false;
        }
        if (str.equalsIgnoreCase(str2)) {
            return true;
        }
        w6.x(str2, str);
        return true;
    }
}
