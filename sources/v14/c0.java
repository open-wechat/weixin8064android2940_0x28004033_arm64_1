package v14;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.io.IOException;
import java.util.List;

/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f377846a = new c0();

    /* renamed from: b, reason: collision with root package name */
    public static String f377847b = "";

    public final String a(String str) {
        if (str == null || str.length() == 0) {
            z = false;
        } else {
            if (f377847b.length() == 0) {
                if (f377847b.length() == 0) {
                    f377847b = w.f377876t.e();
                }
            } else if (!kotlin.jvm.internal.o.b(f377847b, str)) {
            }
            z = false;
        }
        return z ? w.f377876t.b() : w.f377876t.a();
    }

    public final void b(String newVideoPath, boolean z16) throws IOException {
        kotlin.jvm.internal.o.g(newVideoPath, "newVideoPath");
        if (newVideoPath.length() == 0) {
            return;
        }
        String strS = w6.s(newVideoPath);
        w6.v(strS);
        if (z16) {
            w6.u(strS);
        }
    }

    public final String c() {
        new eo.j().b();
        oh5.l lVarD = d("pic/");
        oh5.l lVarD2 = d("video/");
        return ((String) lVarD.f319907d) + "  " + ((String) lVarD2.f319907d) + " total: " + x8.g0(((Number) lVarD.f319908e).longValue() + ((Number) lVarD2.f319908e).longValue());
    }

    public final oh5.l d(String str) {
        ah0.c cVar = new ah0.c("dumpCacheDir");
        String str2 = w.f377876t.a() + str;
        m2.j("MicroMsg.StoryFileNameUtil", "dumpCacheDir cache " + str2, null);
        Iterable iterableT = w6.t(str2, true);
        List listJ = iterableT != null ? e8.j(iterableT) : null;
        if (listJ != null && listJ.size() > 1) {
            ph5.g0.t(listJ, new b0());
        }
        long j16 = 0;
        if (listJ != null) {
            int i16 = 0;
            for (Object obj : listJ) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                x1 x1Var = (x1) obj;
                if (x1Var != null) {
                    StringBuilder sb6 = new StringBuilder("dumpCacheDir ");
                    sb6.append(i16);
                    sb6.append(" filePath: ");
                    String name = x1Var.f199918b;
                    sb6.append(name);
                    sb6.append(" time: ");
                    sb6.append(x1Var.f199921e);
                    sb6.append(" size: ");
                    long j17 = x1Var.f199919c;
                    sb6.append(x8.e0(j17));
                    sb6.append(' ');
                    sb6.append(x1Var.f199917a);
                    m2.j("MicroMsg.StoryFileNameUtil", sb6.toString(), null);
                    kotlin.jvm.internal.o.f(name, "name");
                    if (!kotlin.jvm.internal.o.b(".nomedia", name)) {
                        j16 += j17;
                    }
                }
                i16 = i17;
            }
        }
        StringBuilder sb7 = new StringBuilder("dumpCacheDir ");
        sb7.append(str);
        sb7.append(" totalSize ");
        sb7.append(x8.e0(j16));
        sb7.append(" fileCounts ");
        sb7.append(listJ != null ? Integer.valueOf(listJ.size()) : null);
        sb7.append(" cost:");
        sb7.append(cVar);
        sb7.append(" \n");
        String string = sb7.toString();
        m2.j("MicroMsg.StoryFileNameUtil", string, null);
        return new oh5.l(string, Long.valueOf(j16));
    }

    public final String e(String str, String str2) {
        if (str2 == null) {
            return "";
        }
        String strI = w6.i(str + str2 + ".p", true);
        kotlin.jvm.internal.o.d(strI);
        return strI;
    }
}
