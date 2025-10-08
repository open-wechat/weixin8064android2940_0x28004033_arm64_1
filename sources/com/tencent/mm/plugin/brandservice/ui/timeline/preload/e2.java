package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.pluginsdk.model.t3;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e2 extends jl1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lh4.a f88905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f88906b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f88907c;

    public e2(lh4.a aVar, String str, Continuation continuation) {
        this.f88905a = aVar;
        this.f88906b = str;
        this.f88907c = continuation;
    }

    @Override // jl1.c, jl1.b
    public void a(Object obj, jl1.e downloadResult) {
        kotlin.jvm.internal.o.g(downloadResult, "downloadResult");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "fetchManifest: " + this.f88905a.f298190a.f404521d + '#' + this.f88906b + ", succ:" + downloadResult.f280863a + ", path:" + this.f88905a.f298191b.f405265d + ", url:" + this.f88905a.f298191b.f405266e, null);
        if (!downloadResult.f280863a) {
            Continuation continuation = this.f88907c;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(Boolean.FALSE));
            return;
        }
        String Domain = this.f88905a.f298190a.f404521d;
        kotlin.jvm.internal.o.f(Domain, "Domain");
        ConcurrentHashMap concurrentHashMap = d.f88843a;
        synchronized (d.class) {
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, new IPCString(Domain), b.f88825d, null);
            if (!t3.b()) {
                String PROCESS_TOOLS = z9.f182651c;
                kotlin.jvm.internal.o.f(PROCESS_TOOLS, "PROCESS_TOOLS");
                com.tencent.mm.ipcinvoker.f.a(PROCESS_TOOLS, new IPCString(Domain), c.f88836d, null);
            }
        }
        Continuation continuation2 = this.f88907c;
        Result.Companion companion2 = Result.INSTANCE;
        continuation2.resumeWith(Result.m311constructorimpl(Boolean.TRUE));
    }

    @Override // jl1.b
    public boolean b(Object obj, int i16, HashMap headers) {
        com.tencent.mm.network.h2 connection = (com.tencent.mm.network.h2) obj;
        kotlin.jvm.internal.o.g(connection, "connection");
        kotlin.jvm.internal.o.g(headers, "headers");
        com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.c(headers, "fetchManifest");
        return i16 == 200;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // jl1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.Object r4) {
        /*
            r3 = this;
            com.tencent.mm.network.h2 r4 = (com.tencent.mm.network.h2) r4
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.plugin.webview.core.p1 r0 = com.tencent.mm.plugin.webview.core.r1.f171936a
            java.lang.String r1 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r0 = r0.a()
            if (r0 == 0) goto L20
            com.tencent.mm.sdk.platformtools.r4 r0 = com.tencent.mm.plugin.webview.core.s1.a()
            java.lang.String r1 = "debugCookie"
            r2 = -1
            int r0 = r0.getInt(r1, r2)
            r1 = 1
            if (r0 != r1) goto L20
            goto L21
        L20:
            r1 = 0
        L21:
            if (r1 == 0) goto L2c
            java.lang.String r0 = com.tencent.mm.plugin.brandservice.webprefetcher.debug.b.b()
            java.lang.String r1 = "Cookie"
            r4.e(r1, r0)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.e2.c(java.lang.Object):void");
    }
}
