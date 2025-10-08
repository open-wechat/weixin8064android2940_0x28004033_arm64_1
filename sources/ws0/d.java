package ws0;

import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.q7;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f416844a = new d();

    public final String a() {
        return q7.b("maas_template_cover") + '/';
    }

    public final String b(String str) {
        char[] cArr = z2.f182641a;
        String strB = z2.b(str.getBytes());
        o.f(strB, "getMD5String(...)");
        return strB;
    }
}
