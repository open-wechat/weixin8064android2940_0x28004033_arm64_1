package hb1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheDirectoryDescriptor;
import com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.concurrent.ConcurrentHashMap;
import wq4.t7;

/* loaded from: classes8.dex */
public final class p implements a {

    /* renamed from: d, reason: collision with root package name */
    public final k6 f260431d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f260432e;

    /* renamed from: f, reason: collision with root package name */
    public final String f260433f;

    /* renamed from: g, reason: collision with root package name */
    public final String f260434g;

    /* renamed from: h, reason: collision with root package name */
    public final String f260435h;

    /* renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f260436i;

    public p(k6 k6Var, kotlin.jvm.internal.i iVar) {
        this.f260431d = k6Var;
        String strC1 = k6Var.l2(false).c1();
        kotlin.jvm.internal.o.f(strC1, "versionBuildInfo(...)");
        this.f260433f = strC1;
        int i16 = k6Var.f70472o.f72851g;
        String strValueOf = i16 != 1 ? i16 != 2 ? String.valueOf(k6Var.A1()) : "DEMO" : "TEST";
        this.f260434g = strValueOf;
        WebRenderingCacheDirectoryDescriptor webRenderingCacheDirectoryDescriptor = k6Var.a0().Z1;
        String str = webRenderingCacheDirectoryDescriptor != null ? webRenderingCacheDirectoryDescriptor.f82122d : null;
        if (str == null || str.length() == 0) {
            this.f260432e = false;
            this.f260435h = "";
        } else {
            this.f260432e = true;
            this.f260435h = str + '_' + strC1.hashCode() + '_' + strValueOf;
        }
        this.f260436i = new ConcurrentHashMap();
    }

    public final t7 a(String str) {
        ConcurrentHashMap concurrentHashMap = this.f260436i;
        t7 t7Var = (t7) concurrentHashMap.get(str);
        if (t7Var == null) {
            String strC = c(str);
            long jL = w6.l(strC);
            if (jL > 0) {
                t7Var = new t7();
                try {
                    t7Var.parseFrom(w6.O(strC, 0, (int) jL));
                } catch (IOException unused) {
                    w6.h(strC);
                }
                concurrentHashMap.put(str, t7Var);
            }
        }
        return t7Var;
    }

    public final WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel b(String str) {
        String str2 = this.f260431d.f70470m;
        kotlin.jvm.internal.o.f(str2, "getAppId(...)");
        return new WebRenderingCacheIPCOperations$WebRenderingCacheRecordParcel(str2, this.f260433f, this.f260434g, str, null);
    }

    public final String c(String str) throws UnsupportedEncodingException {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f260435h);
        sb6.append('_');
        String strEncode = URLEncoder.encode(str, rv.f32703b);
        kotlin.jvm.internal.o.f(strEncode, "encode(...)");
        sb6.append(strEncode);
        sb6.append(".rc");
        return sb6.toString();
    }
}
