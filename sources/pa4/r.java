package pa4;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import wq4.c96;

/* loaded from: classes9.dex */
public final class r implements q {
    @Override // pa4.q
    public void a(String mediaId, double d16) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "defaultXUpdateCallback onDownloadProgress", null);
    }

    @Override // pa4.q
    public void b(String mediaId, String path) throws IOException {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(path, "path");
        c96 c96Var = null;
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "defaultXUpdateCallback onDownloadSuccess", null);
        c0 c0Var = c0.f326176a;
        String string = r4.H("MMKV_NAME_XUPDATE_DIALOGINFO").getString(mediaId, null);
        if (string != null) {
            c96Var = new c96();
            c96Var.fromJson(string);
        }
        if (c96Var != null) {
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            c0Var.k(context, c96Var);
        }
    }

    @Override // pa4.q
    public void c(String mediaId, String msg) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.e("MicroMsg.XUpdate.XUpdateHelper", "defaultXUpdateCallback onDownloadFail() called with: mediaId = " + mediaId + ", msg = " + msg, null);
    }

    @Override // pa4.q
    public void d(String mediaId, c96 info) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.XUpdate.XUpdateHelper", "defaultXUpdateCallback onMergeSuccess", null);
        ((la4.o) ((ma4.e) n0.c(ma4.e.class))).aa(a3.f181960a, e0.f326186d.b().f396247g);
    }
}
