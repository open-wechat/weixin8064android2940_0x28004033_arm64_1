package vj4;

import android.net.Uri;
import com.tencent.mm.app.z;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import rj1.c1;
import sj1.f0;
import vk4.k0;
import wk5.i0;

/* loaded from: classes6.dex */
public abstract class s {

    /* renamed from: a */
    public static final oh5.g f383556a = oh5.h.a(o.f383545d);

    public static final long a(String str, k0 k0Var, long j16) {
        long jB = k0Var.b(str, j16) - j16;
        if (jB > 0) {
            return jB;
        }
        return 0L;
    }

    public static final r b() {
        if (a3.q()) {
            return r.f383552f;
        }
        String str = z.f51272c;
        if (!(str == null || str.length() == 0)) {
            kotlin.jvm.internal.o.d(str);
            if (i0.l(str, ":tools", false)) {
                return r.f383553g;
            }
        }
        return r.f383551e;
    }

    public static final void c(long j16, long j17, int i16) {
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1281L, j16, j17);
        g0Var.B(i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? i16 != 5 ? 1287L : 1286L : 1285L : 1284L : 1282L : 1283L, j16, j17);
    }

    public static final String d(String str, k0 k0Var, long j16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(k0Var.b(str, j16) - j16);
        sb6.append(',');
        return sb6.toString();
    }

    public static final void e(int i16, int i17) {
        c(0L, i16, i17);
    }

    public static final void f(int i16, int i17) {
        c(6L, i16, i17);
    }

    public static final void g(int i16) {
        g0.INSTANCE.B(1200L, 0L, i16);
    }

    public static final void h(int i16, int i17) {
        c(2L, i16, i17);
    }

    public static final void i(int i16, String url, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27) {
        kotlin.jvm.internal.o.g(url, "url");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append(",");
        sb6.append(r0.b(url, ProtocolPackage.ServerEncoding));
        sb6.append(",");
        ((c1) ((f0) ((oh5.n) f383556a).getValue())).getClass();
        String strI = com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.i(url, false);
        if (strI == null) {
            strI = "";
        }
        sb6.append(strI);
        sb6.append(",");
        sb6.append(z16 ? 1 : 0);
        sb6.append(",");
        sb6.append(z17 ? 1 : 0);
        sb6.append(",");
        sb6.append(Uri.parse(url).getHost());
        sb6.append(",");
        sb6.append(z18 ? 1 : 0);
        sb6.append(",");
        sb6.append(z19 ? 1 : 0);
        sb6.append(",");
        sb6.append(z26 ? 1 : 0);
        sb6.append(",");
        sb6.append(z27 ? 1 : 0);
        g0.INSTANCE.kvStat(18919, sb6.toString());
    }
}
