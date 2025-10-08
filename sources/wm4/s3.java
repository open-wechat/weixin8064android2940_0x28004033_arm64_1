package wm4;

import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class s3 implements lc0.t {

    /* renamed from: a */
    public static final s3 f393929a = new s3();

    public String a(String key) {
        String str;
        String strGa;
        kotlin.jvm.internal.o.g(key, "key");
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_c42c04f5", key);
        if (wxUdrResourceMa != null && (str = wxUdrResourceMa.virtualPath) != null && (strGa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ga(str)) != null && w6.k(strGa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisResourceManager", "model: ".concat(key), null);
            return strGa;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WeVisResourceManager", "model not exist on UDR: ".concat(key), null);
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        return a3.f393682a.f(key);
    }
}
