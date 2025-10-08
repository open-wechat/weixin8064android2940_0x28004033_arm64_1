package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.List;

/* loaded from: classes4.dex */
public final class y1 {

    /* renamed from: a */
    public static final y1 f89107a = new y1();

    /* renamed from: b */
    public static final oh5.g f89108b = oh5.h.a(x1.f89096d);

    public static final String b(String url) {
        String strA;
        kotlin.jvm.internal.o.g(url, "url");
        StringBuilder sb6 = new StringBuilder();
        sb6.append((String) ((oh5.n) f89108b).getValue());
        sb6.append("pic_");
        try {
            strA = com.tencent.mm.sdk.platformtools.z2.a(URLDecoder.decode(Uri.parse(url).buildUpon().clearQuery().build().toString(), ProtocolPackage.ServerEncoding));
        } catch (RuntimeException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebImagePreloadLogic", "parse url fail: " + e16.getMessage(), null);
            strA = null;
        }
        sb6.append(strA);
        return sb6.toString();
    }

    public final InputStream a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        kotlin.jvm.internal.o.d(str);
        String strB = b(str);
        if (w6.k(strB)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebImagePreloadLogic", "get cachePath ok, url = " + str + ", path = " + strB, null);
            return w6.F(strB);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebImagePreloadLogic", "get cachePath fail, url = " + str + ", path = " + strB, null);
        return null;
    }

    public final void c(List list, int i16) {
        if (x8.L0(list)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("preloadPics, length = ");
        kotlin.jvm.internal.o.d(list);
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebImagePreloadLogic", sb6.toString(), null);
        for (String str : ph5.n0.I0(list, 3)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            wu0.f fVar = new wu0.f();
            fVar.f417281b = true;
            fVar.f417280a = false;
            fVar.f417285f = b(str);
            vu0.a.b().i(str, null, fVar.a(), new w1(jCurrentTimeMillis, null));
        }
    }
}
