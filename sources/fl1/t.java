package fl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.List;
import sj1.b0;
import wk5.i0;

/* loaded from: classes.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f231306d;

    public t(List list) {
        this.f231306d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16;
        for (b0 b0Var : this.f231306d) {
            String url = b0Var.f356750a;
            kotlin.jvm.internal.o.f(url, "url");
            if (i0.w(url, "http", false) && b0Var.f356760k != null) {
                String strA = u.a(b0Var.f356750a);
                String strB = u.b(strA, b0Var);
                if (strA.length() > 0) {
                    if (strB.length() > 0) {
                        m2.j("MicroMsg.WebPrefetcherUrlQueryManager", "saveUrlQueryList key: " + strA + ", encodeQueryList " + strB, null);
                        ((r4) u.f231307a.i()).A(strA, strB);
                    } else {
                        y3 y3Var = u.f231307a;
                        if (y3Var.m(strA)) {
                            m2.j("MicroMsg.WebPrefetcherUrlQueryManager", "saveUrlQueryList remove key: ".concat(strA), null);
                            y3Var.getClass();
                            int i17 = y3Var.f182386b;
                            if (i17 >= 0) {
                                while (true) {
                                    r4 r4Var = (r4) com.tencent.mm.sdk.platformtools.o.h(y3Var, y3Var.e(i16), 0L, 2, null);
                                    if (r4Var != null) {
                                        r4Var.remove(strA);
                                    }
                                    i16 = i16 != i17 ? i16 + 1 : 0;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
