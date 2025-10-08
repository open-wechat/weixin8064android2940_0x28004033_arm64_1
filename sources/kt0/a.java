package kt0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f294009a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final String f294010b;

    static {
        String str = q7.b("finder") + '/';
        m2.j("MMPMediaFileCachePathRouter", "FINDER_DATA_ROOT=" + str, null);
        m2.j("MMPMediaFileCachePathRouter", "FINDER_LIVE_ROOT=" + (q7.b("live") + '/'), null);
        m2.j("MMPMediaFileCachePathRouter", "FINDER_POSTING_ROOT=" + (q7.b("finderposting") + '/'), null);
        String str2 = str + "video/";
        m2.j("MMPMediaFileCachePathRouter", "FINDER_VIDEO_DIR=" + str2, null);
        f294010b = str2;
    }

    public final String a(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(f294010b);
        StringBuilder sb7 = new StringBuilder("finder_video_");
        sb7.append(str);
        sb7.append('_');
        if (x8.K0(str2)) {
            if (str3 == null) {
                str3 = "";
            }
            char[] cArr = z2.f182641a;
            str2 = z2.b(str3.getBytes());
        }
        sb7.append(str2);
        sb6.append(sb7.toString());
        return sb6.toString();
    }
}
