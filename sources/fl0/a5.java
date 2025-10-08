package fl0;

import android.content.Context;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg;
import java.util.ArrayList;
import java.util.List;

@cv4.b
/* loaded from: classes11.dex */
public final class a5 extends bv4.w implements com.tencent.mm.feature.performance.api.a, Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static boolean f231017e;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f231018f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f231019g = oh5.h.b(oh5.i.f319903d, w4.f231235d);

    /* renamed from: d, reason: collision with root package name */
    public IThreadProfiler$PthreadHookMsg f231020d;

    public IThreadProfiler$PthreadHookMsg aa() {
        String strV;
        IThreadProfiler$PthreadHookMsg iThreadProfiler$PthreadHookMsg;
        synchronized (this) {
            if (!f231017e) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfilerFeatureService", "dumpPthreadHookMsg, unable", null);
                return this.f231020d;
            }
            if (this.f231020d != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfilerFeatureService", "dumpPthreadHookMsg, caching", null);
                return this.f231020d;
            }
            ne3.b bVar = (ne3.b) ke3.a.INSTANCE.a(ne3.b.class);
            if (bVar != null && (strV = bVar.v()) != null) {
                if (com.tencent.mm.vfs.w6.k(strV)) {
                    String strE = je3.d.e(strV);
                    if (strE != null) {
                        IThreadProfiler$PthreadHookMsg.Companion.getClass();
                        try {
                            iThreadProfiler$PthreadHookMsg = (IThreadProfiler$PthreadHookMsg) new com.google.gson.i().b(strE, IThreadProfiler$PthreadHookMsg.class);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.PthreadHookMsg", e16, "parse json failed", new Object[0]);
                            iThreadProfiler$PthreadHookMsg = null;
                        }
                        if (iThreadProfiler$PthreadHookMsg != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfilerFeatureService", "dumpPthreadHookMsg, json updated", null);
                            this.f231020d = iThreadProfiler$PthreadHookMsg;
                        }
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfilerFeatureService", "dumpPthreadHookMsg, json not found", null);
                }
            }
            return this.f231020d;
        }
    }

    public void da() {
        if (f231017e) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfilerFeatureService", "Enable pthread hook", null);
        StringBuilder sb6 = new StringBuilder("<cmd><diagnostic><PthreadHook\n enable='1' process='");
        sb6.append(com.tencent.mm.sdk.platformtools.a3.q() ? "mm" : com.tencent.mm.sdk.platformtools.a3.m() ? "appbrand" : com.tencent.mm.sdk.platformtools.a3.v() ? "tools" : FlattProperty.PROC_ALL);
        sb6.append("' duration='1' hook='.*\\.so$' thread='.*'/></diagnostic></cmd>");
        ke3.a.INSTANCE.c(sb6.toString());
        f231017e = true;
    }

    public oh5.l fa(int i16) {
        String java;
        IThreadProfiler$PthreadHookMsg.PthreadMsg pthreadMsgMa = ma(i16);
        if (pthreadMsgMa == null || (java = pthreadMsgMa.getJava()) == null) {
            return null;
        }
        vk5.f fVar = new vk5.f((vk5.g) vk5.d0.h(ph5.n0.H(wk5.n0.b0(java, new String[]{";"}, false, 0, 6, null)), x4.f231239d));
        if (fVar.hasNext()) {
            return wi.e.f392165a.b((String) fVar.next());
        }
        return null;
    }

    public oh5.l ga(int i16) {
        String str;
        int i17;
        IThreadProfiler$PthreadHookMsg.PthreadMsg pthreadMsgMa = ma(i16);
        if (pthreadMsgMa == null || (str = pthreadMsgMa.getNative()) == null) {
            return null;
        }
        vk5.f fVar = new vk5.f((vk5.g) vk5.d0.h(ph5.n0.H(wk5.n0.b0(str, new String[]{";"}, false, 0, 6, null)), y4.f231244d));
        if (!fVar.hasNext()) {
            return null;
        }
        String stackLine = (String) fVar.next();
        kotlin.jvm.internal.o.g(stackLine, "stackLine");
        String string = wk5.n0.q0(stackLine).toString();
        if (!wk5.i0.x(string, "#pc ", false, 2, null)) {
            return null;
        }
        if (!wk5.i0.l(string, ".so)", false) && !wk5.n0.y(string, ".so", false)) {
            return null;
        }
        String strSubstring = string.substring(4);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        int I = wk5.n0.I(strSubstring, " ", 0, false, 6, null);
        if (I <= 0) {
            return null;
        }
        String strSubstring2 = strSubstring.substring(0, I);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        int I2 = wk5.n0.I(strSubstring, ".so", 0, false, 6, null);
        int i18 = I + 1;
        if (I2 <= i18) {
            return null;
        }
        String strSubstring3 = strSubstring.substring(i18, I2);
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        int iM = wk5.n0.M(strSubstring3, "/lib", 0, false, 6, null);
        if (iM <= 0 || (i17 = iM + 4) >= strSubstring3.length()) {
            return null;
        }
        String strSubstring4 = strSubstring3.substring(i17);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        return new oh5.l(strSubstring4, strSubstring2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0047 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg.PthreadMsg ma(int r8) {
        /*
            r7 = this;
            java.util.List r0 = r7.sa()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L4a
            java.lang.Object r1 = r0.next()
            r2 = r1
            com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg$PthreadMsg r2 = (com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg.PthreadMsg) r2
            java.util.List r2 = r2.getThreads()
            r3 = 0
            if (r2 == 0) goto L47
            boolean r4 = r2.isEmpty()
            r5 = 1
            if (r4 == 0) goto L25
        L23:
            r2 = r3
            goto L44
        L25:
            java.util.Iterator r2 = r2.iterator()
        L29:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L23
            java.lang.Object r4 = r2.next()
            com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg$ThreadMsg r4 = (com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg.ThreadMsg) r4
            java.lang.String r4 = r4.getTid()
            java.lang.String r6 = java.lang.String.valueOf(r8)
            boolean r4 = kotlin.jvm.internal.o.b(r4, r6)
            if (r4 == 0) goto L29
            r2 = r5
        L44:
            if (r2 != r5) goto L47
            r3 = r5
        L47:
            if (r3 == 0) goto L8
            goto L4b
        L4a:
            r1 = 0
        L4b:
            com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg$PthreadMsg r1 = (com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg.PthreadMsg) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.a5.ma(int):com.tencent.mm.feature.performance.api.IThreadProfiler$PthreadHookMsg$PthreadMsg");
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ThreadProfilerFeatureService", "clear", null);
            this.f231020d = null;
            f231018f = false;
        }
    }

    public List sa() {
        List listD0;
        synchronized (this) {
            List[] listArr = new List[2];
            IThreadProfiler$PthreadHookMsg iThreadProfiler$PthreadHookMsg = this.f231020d;
            listArr[0] = iThreadProfiler$PthreadHookMsg != null ? iThreadProfiler$PthreadHookMsg.getNotExited() : null;
            IThreadProfiler$PthreadHookMsg iThreadProfiler$PthreadHookMsg2 = this.f231020d;
            listArr[1] = iThreadProfiler$PthreadHookMsg2 != null ? iThreadProfiler$PthreadHookMsg2.getNotReleased() : null;
            List<Iterable> listI = ph5.c0.i(listArr);
            ArrayList arrayList = new ArrayList();
            for (Iterable iterable : listI) {
                if (iterable == null) {
                    iterable = ph5.p0.f327427d;
                }
                ph5.h0.u(arrayList, iterable);
            }
            listD0 = ph5.n0.D0(arrayList, new z4());
        }
        return listD0;
    }
}
