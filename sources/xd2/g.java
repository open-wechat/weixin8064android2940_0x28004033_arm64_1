package xd2;

import android.webkit.URLUtil;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.List;
import nt0.kc;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: c */
    public static int f422659c;

    /* renamed from: a */
    public static final g f422657a = new g();

    /* renamed from: b */
    public static final List f422658b = new ArrayList();

    /* renamed from: d */
    public static final oh5.g f422660d = oh5.h.a(f.f422656d);

    public final void a(String liveType) {
        kotlin.jvm.internal.o.g(liveType, "liveType");
        m2.j("FinderAnchorUploadCoverPrepareCgiCache", "#clearLocalSelectCache liveType=".concat(liveType), null);
        e().putString(b(liveType), "");
        e().putInt(c(liveType), 0);
    }

    public final String b(String str) {
        StringBuilder sb6 = new StringBuilder("path_");
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        sb6.append(bVarV2 != null ? bVarV2.field_username : null);
        sb6.append('_');
        sb6.append(str);
        return sb6.toString();
    }

    public final String c(String str) {
        StringBuilder sb6 = new StringBuilder("time_");
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        sb6.append(bVarV2 != null ? bVarV2.field_username : null);
        sb6.append('_');
        sb6.append(str);
        return sb6.toString();
    }

    public final e d(String liveType) {
        kotlin.jvm.internal.o.g(liveType, "liveType");
        String string = e().getString(b(liveType), "");
        m2.j("FinderAnchorUploadCoverPrepareCgiCache", "#getLocalSelectCache liveType=" + liveType + " cachePath=" + string, null);
        if (string != null && (URLUtil.isNetworkUrl(string) || w6.k(string))) {
            return new e(string, e().getInt(c(liveType), 0));
        }
        m2.j("FinderAnchorUploadCoverPrepareCgiCache", "#getLocalSelectCache file not exist", null);
        return null;
    }

    public final r4 e() {
        return (r4) ((oh5.n) f422660d).getValue();
    }

    public final void f(String path, String liveType) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(liveType, "liveType");
        m2.j("FinderAnchorUploadCoverPrepareCgiCache", "#saveLocalSelectCache liveType=" + liveType + " path=" + path, null);
        e().putString(b(liveType), path);
        e().putInt(c(liveType), kc.e());
    }
}
