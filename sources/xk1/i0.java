package xk1;

import android.content.MutableContextWrapper;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f1;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import wq4.m96;

/* loaded from: classes6.dex */
public final class i0 {

    /* renamed from: a */
    public static final i0 f424380a = new i0();

    /* renamed from: b */
    public static final ConcurrentHashMap f424381b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f424382c = new ConcurrentHashMap();

    public static final void a(i0 i0Var, int i16) {
        synchronized (i0Var) {
            if (i16 == 6) {
                return;
            }
            m2.j("MicroMsg.Preload.TmplWebViewManager", "[preloadWebViewInner]tmplParams: " + i16, null);
            m96 m96VarC = uk1.l.c(i16);
            if (m96VarC != null) {
                ConcurrentHashMap concurrentHashMap = f424381b;
                if (concurrentHashMap.containsKey(Integer.valueOf(i16))) {
                    m2.j("MicroMsg.Preload.TmplWebViewManager", "preload skip when exist:" + i16, null);
                } else {
                    d0 d0VarB = f424380a.b(m96VarC, new MutableContextWrapper(a3.f181960a));
                    if (d0VarB != null) {
                        concurrentHashMap.put(Integer.valueOf(i16), d0VarB);
                        f0 f0Var = new f0(i16, d0VarB);
                        ConcurrentHashMap concurrentHashMap2 = d0VarB.Z;
                        ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) concurrentHashMap2.get(-103);
                        if (concurrentLinkedDeque == null) {
                            concurrentLinkedDeque = new ConcurrentLinkedDeque();
                            concurrentHashMap2.put(-103, concurrentLinkedDeque);
                        }
                        concurrentLinkedDeque.add(f0Var);
                        m2.j("MicroMsg.Preload.TmplWebViewManager", "preload:" + i16 + ", " + d0VarB.V(), null);
                    }
                }
            }
        }
    }

    public final d0 b(m96 m96Var, MutableContextWrapper mutableContextWrapper) {
        int i16 = m96Var.f404783d;
        if (i16 == -1) {
            m2.s("MicroMsg.Preload.TmplWebViewManager", "[preloadWebViewInner] empty tmplType %d", Integer.valueOf(i16));
            return null;
        }
        if (x8.K0(m96Var.f404785f)) {
            m2.s("MicroMsg.Preload.TmplWebViewManager", "[preloadWebViewInner] initUrl " + m96Var.f404785f + " is empty", null);
            return null;
        }
        if (!w6.k(m96Var.f404786g)) {
            m2.s("MicroMsg.Preload.TmplWebViewManager", "[preloadWebViewInner] filePath %s isn't exist", m96Var.f404786g);
            return null;
        }
        try {
            CopyOnWriteArrayList copyOnWriteArrayList = MMWebView.E;
            WebView.H0(mutableContextWrapper, f1.WV_KIND_PINUS, a3.q() ? "mm" : "tools", null);
            d0 d0Var = new d0(m96Var, new e0(mutableContextWrapper));
            d0Var.q0();
            return d0Var;
        } catch (Exception e16) {
            m2.s("MicroMsg.Preload.TmplWebViewManager", "createWebView ex " + e16.getMessage(), null);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x006c A[Catch: all -> 0x00fa, TRY_ENTER, TryCatch #0 {, blocks: (B:42:0x000d, B:44:0x001c, B:46:0x0026, B:48:0x002f, B:50:0x0039, B:54:0x0046, B:57:0x006c, B:59:0x007b, B:61:0x0083, B:64:0x00a9, B:65:0x00c6), top: B:75:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final xk1.d0 c(android.content.Context r11, int r12, android.content.Intent r13, long r14) {
        /*
            r10 = this;
            java.lang.String r0 = "pick cached:"
            java.lang.String r1 = "pick null when tmpl not ready:"
            java.lang.String r2 = "pick null:"
            java.lang.String r3 = "pick started:"
            monitor-enter(r10)
            java.util.concurrent.ConcurrentHashMap r4 = xk1.i0.f424382c     // Catch: java.lang.Throwable -> Lfa
            java.lang.Integer r5 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.Object r5 = r4.get(r5)     // Catch: java.lang.Throwable -> Lfa
            xk1.d0 r5 = (xk1.d0) r5     // Catch: java.lang.Throwable -> Lfa
            r6 = 0
            if (r5 == 0) goto L6c
            java.lang.String r7 = "intent"
            kotlin.jvm.internal.o.g(r13, r7)     // Catch: java.lang.Throwable -> Lfa
            boolean r7 = r5.I     // Catch: java.lang.Throwable -> Lfa
            r8 = 0
            if (r7 == 0) goto L44
            java.lang.String r7 = "rawUrl"
            java.lang.String r13 = r13.getStringExtra(r7)     // Catch: java.lang.Throwable -> Lfa
            if (r13 == 0) goto L38
            java.lang.String r7 = "http://"
            java.lang.String r9 = "https://"
            java.lang.String r13 = wk5.i0.u(r13, r7, r9, r8)     // Catch: java.lang.Throwable -> Lfa
            goto L39
        L38:
            r13 = r6
        L39:
            java.lang.String r7 = r5.i()     // Catch: java.lang.Throwable -> Lfa
            boolean r13 = kotlin.jvm.internal.o.b(r13, r7)     // Catch: java.lang.Throwable -> Lfa
            if (r13 == 0) goto L44
            r8 = 1
        L44:
            if (r8 == 0) goto L6c
            java.lang.String r13 = "MicroMsg.Preload.TmplWebViewManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lfa
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Lfa
            r0.append(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r1 = ", "
            r0.append(r1)     // Catch: java.lang.Throwable -> Lfa
            int r1 = r5.V()     // Catch: java.lang.Throwable -> Lfa
            r0.append(r1)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lfa
            com.tencent.mm.sdk.platformtools.m2.j(r13, r0, r6)     // Catch: java.lang.Throwable -> Lfa
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Lfa
            r4.remove(r12)     // Catch: java.lang.Throwable -> Lfa
            monitor-exit(r10)
            goto Ld9
        L6c:
            java.util.concurrent.ConcurrentHashMap r13 = xk1.i0.f424381b     // Catch: java.lang.Throwable -> Lfa
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.Object r3 = r13.get(r3)     // Catch: java.lang.Throwable -> Lfa
            r5 = r3
            xk1.d0 r5 = (xk1.d0) r5     // Catch: java.lang.Throwable -> Lfa
            if (r5 == 0) goto Lc6
            r3 = -102(0xffffffffffffff9a, float:NaN)
            boolean r3 = r5.p0(r3)     // Catch: java.lang.Throwable -> Lfa
            if (r3 == 0) goto La9
            java.lang.Integer r1 = java.lang.Integer.valueOf(r12)     // Catch: java.lang.Throwable -> Lfa
            r13.remove(r1)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r13 = "MicroMsg.Preload.TmplWebViewManager"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lfa
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lfa
            r1.append(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r12 = ", "
            r1.append(r12)     // Catch: java.lang.Throwable -> Lfa
            int r12 = r5.V()     // Catch: java.lang.Throwable -> Lfa
            r1.append(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r12 = r1.toString()     // Catch: java.lang.Throwable -> Lfa
            com.tencent.mm.sdk.platformtools.m2.j(r13, r12, r6)     // Catch: java.lang.Throwable -> Lfa
            monitor-exit(r10)
            goto Ld9
        La9:
            java.lang.String r13 = "MicroMsg.Preload.TmplWebViewManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lfa
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lfa
            r0.append(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r1 = ", "
            r0.append(r1)     // Catch: java.lang.Throwable -> Lfa
            int r1 = r5.V()     // Catch: java.lang.Throwable -> Lfa
            r0.append(r1)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lfa
            com.tencent.mm.sdk.platformtools.m2.s(r13, r0, r6)     // Catch: java.lang.Throwable -> Lfa
        Lc6:
            java.lang.String r13 = "MicroMsg.Preload.TmplWebViewManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lfa
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lfa
            r0.append(r12)     // Catch: java.lang.Throwable -> Lfa
            java.lang.String r12 = r0.toString()     // Catch: java.lang.Throwable -> Lfa
            com.tencent.mm.sdk.platformtools.m2.s(r13, r12, r6)     // Catch: java.lang.Throwable -> Lfa
            monitor-exit(r10)
            r5 = r6
        Ld9:
            if (r5 == 0) goto Lf9
            com.tencent.mm.ui.widget.MMWebView r12 = r5.f171880a
            qo4.i2 r13 = r12.getPerformanceHelper()
            java.lang.String r0 = "onCreateStart"
            r13.a(r0, r14)
            r12.f(r11)
            qo4.i2 r11 = r12.getPerformanceHelper()
            java.lang.String r12 = "onCreateEnd"
            long r13 = java.lang.System.currentTimeMillis()
            r11.a(r12, r13)
            return r5
        Lf9:
            return r6
        Lfa:
            r11 = move-exception
            monitor-exit(r10)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: xk1.i0.c(android.content.Context, int, android.content.Intent, long):xk1.d0");
    }

    public final void d(int i16) {
        if (com.tencent.mm.plugin.brandservice.ui.timeline.preload.g0.a().getBoolean("preload_tmpl_test_no_preload_next", false)) {
            return;
        }
        m2.j("MicroMsg.Preload.TmplWebViewManager", "tryPreloadTmplWebview:" + i16, null);
        ah0.v.V(new h0(i16));
    }
}
