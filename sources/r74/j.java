package r74;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import wk5.n0;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f342983a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final String f342984b;

    static {
        String strB = q7.b("tingCache");
        m2.j("MicroMsg.TingDownloadHelper", "saveDir=" + strB, null);
        f342984b = strB;
    }

    public final String a(String str) {
        if (str == null || n0.K(str)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("/pic_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        return f342984b + sb6.toString();
    }
}
