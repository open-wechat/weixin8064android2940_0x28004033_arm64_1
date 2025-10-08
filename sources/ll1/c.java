package ll1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;
import iw1.e0;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import wq4.mx6;
import wq4.vq;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    public static final c f298678a = new c();

    /* renamed from: b */
    public static final oh5.g f298679b = h.a(b.f298677d);

    /* renamed from: c */
    public static Boolean f298680c;

    public static final boolean a() {
        if (f298680c == null) {
            boolean z16 = true;
            int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_webview_prefetcher_enable_download_pkg_by_http, 1);
            if (iSa != 1) {
                String str = z.f182616a;
                z16 = false;
            }
            f298680c = Boolean.valueOf(z16);
            m2.j("MicroMsg.WebPrefetcherPkgManager", "initWebPrefetcherPkgConfig enableDownloadPkgByHttp config: " + iSa + ", enable: " + f298680c, null);
        }
        Boolean bool = f298680c;
        o.d(bool);
        return bool.booleanValue();
    }

    public static final mx6 b(String appId, String pkgVersion) throws IllegalAccessException, InstantiationException {
        byte[] bArrJ;
        o.g(appId, "appId");
        o.g(pkgVersion, "pkgVersion");
        Object obj = null;
        if (!(appId.length() > 0)) {
            return null;
        }
        c cVar = f298678a;
        String strC = cVar.c(appId, pkgVersion);
        r4 r4VarD = cVar.d();
        o.f(r4VarD, "<get-pkgVersionManager>(...)");
        if (r4VarD.f(strC) && (bArrJ = r4VarD.j(strC)) != null) {
            if (!(bArrJ.length == 0)) {
                try {
                    Object objNewInstance = mx6.class.newInstance();
                    ((com.tencent.mm.protobuf.f) objNewInstance).parseFrom(bArrJ);
                    obj = (com.tencent.mm.protobuf.f) objNewInstance;
                } catch (Exception e16) {
                    m2.n("MultiProcessMMKV.decodeProtoBuffer", e16, "decode ProtoBuffer", new Object[0]);
                }
            }
        }
        return (mx6) obj;
    }

    public static final void e(mx6 mx6Var) {
        if (mx6Var == null) {
            return;
        }
        m2.j("MicroMsg.WebPrefetcherPkgManager", "saveCurrentPkgInfo appId: " + mx6Var.f405243d + ", pkgVersion: " + mx6Var.f405245f, null);
        ih4.z zVar = ih4.z.f270130a;
        String appId = mx6Var.f405243d;
        o.f(appId, "appId");
        vq vqVar = new vq();
        String str = mx6Var.f405243d;
        if (str == null) {
            str = "";
        }
        vqVar.f412730d = str;
        String str2 = mx6Var.f405244e;
        if (str2 == null) {
            str2 = "";
        }
        vqVar.f412731e = str2;
        String str3 = mx6Var.f405245f;
        vqVar.f412735i = str3 != null ? str3 : "";
        zVar.n(appId, vqVar);
    }

    public final String c(String str, String str2) {
        if (str2.length() == 0) {
            return str;
        }
        return str + '_' + str2.hashCode();
    }

    public final r4 d() {
        return (r4) ((n) f298679b).getValue();
    }
}
