package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class i1 {

    /* renamed from: e */
    public static boolean f382033e;

    /* renamed from: a */
    public static final i1 f382029a = new i1();

    /* renamed from: b */
    public static final String f382030b = vj0.b.h() + "live/makeup";

    /* renamed from: c */
    public static final String f382031c = vj0.b.h() + "live/makeup_v_001";

    /* renamed from: d */
    public static final kotlinx.coroutines.sync.d f382032d = kotlinx.coroutines.sync.l.a(false, 1, null);

    /* renamed from: f */
    public static final List f382034f = new ArrayList();

    /* renamed from: g */
    public static String f382035g = "";

    /* renamed from: h */
    public static String f382036h = "";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0013  */
    /* JADX WARN: Type inference failed for: r8v0, types: [vi0.v0] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v29, types: [java.lang.Boolean, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(vi0.v0 r8, kotlin.coroutines.Continuation r9) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vi0.i1.a(vi0.v0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final w0 b(String id6) {
        Object next;
        kotlin.jvm.internal.o.g(id6, "id");
        Iterator it = f382034f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((w0) next).f382101a, id6)) {
                break;
            }
        }
        return (w0) next;
    }

    public final boolean c() {
        Iterator it = f382034f.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            if (d.f381963a.c(b.f381951f, ((w0) it.next()).f382105e)) {
                z16 = true;
            }
        }
        return z16;
    }

    public final void d(String resUrl, String resMd5) {
        kotlin.jvm.internal.o.g(resUrl, "resUrl");
        kotlin.jvm.internal.o.g(resMd5, "resMd5");
        f382035g = resUrl;
        f382036h = resMd5;
        m2.j("LiveMakeupUtil", "#updateResUrl resUrl=" + resUrl + " resMd5=" + resMd5, null);
    }
}
