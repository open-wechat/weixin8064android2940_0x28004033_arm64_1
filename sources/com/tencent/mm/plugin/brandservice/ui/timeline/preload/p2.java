package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.fa;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import wq4.kx6;
import wq4.lz2;
import wq4.mz2;

/* loaded from: classes6.dex */
public final class p2 {

    /* renamed from: a */
    public static final p2 f89035a = new p2();

    /* renamed from: b */
    public static final y3 f89036b;

    /* renamed from: c */
    public static final y3 f89037c;

    /* renamed from: d */
    public static final y3 f89038d;

    /* renamed from: e */
    public static final oh5.g f89039e;

    /* renamed from: f */
    public static final oh5.g f89040f;

    static {
        new y3(y2.a(), 43200L);
        f89036b = new y3(y2.a(), 604800L);
        f89037c = new y3(y2.a(), 86400L);
        f89038d = new y3(y2.a(), 604800L);
        f89039e = oh5.h.a(o2.f89020d);
        f89040f = oh5.h.a(i2.f88950d);
    }

    public static final void a(p2 p2Var, String str, String str2, fl1.o oVar, int i16, Map map, lh4.a aVar) {
        p2Var.getClass();
        boolean zA = gl1.c.a();
        com.tencent.mm.protobuf.g gVar = (com.tencent.mm.protobuf.g) ((oh5.n) oVar.f231298v).getValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "fetchContent businessData: " + yy0.j1.b(gVar) + ", enableFetchByTransfer: " + zA, null);
        gl1.b bVar = new gl1.b(str, oVar, str2, map);
        String strB = yy0.j1.b(gVar);
        if (strB == null) {
            strB = "";
        }
        bVar.f254260e = strB;
        d2 d2Var = new d2(str, oVar, str2, map, aVar);
        Iterator it = ((ArrayList) gl1.c.f254262b).iterator();
        while (it.hasNext()) {
            hl1.e eVar = (hl1.e) it.next();
            if (eVar.a(bVar) && eVar.b(bVar, d2Var)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcherContentManager", "fetchContent by " + eVar.name() + ", url: %s", bVar.f254256a);
                return;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:518|520|595|540|541|587|542|(7:544|545|589|546|547|593|548)(1:551)|552|(1:554)(1:555)|559) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:544|545|589|546|547|593|548) */
    /* JADX WARN: Code restructure failed: missing block: B:549:0x127a, code lost:
    
        r70 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:550:0x127d, code lost:
    
        r69 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:557:0x12e3, code lost:
    
        r68 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:558:0x12e6, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e(r3, "Report Error", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:600:0x122f, code lost:
    
        r8 = r8;
        r16 = r0;
        r4 = r2;
        r28 = r9;
        r2 = r71;
        r67 = r15;
        r0 = r14;
        r9 = r3;
        r15 = r21;
        r14 = r7;
        r7 = r25;
        r3 = r6;
        r13 = r70;
        r12 = r22;
        r6 = r26;
     */
    /* JADX WARN: Path cross not found for [B:412:0x0829, B:433:0x0976], limit reached: 298 */
    /* JADX WARN: Path cross not found for [B:498:0x0f3e, B:502:0x0f4f], limit reached: 298 */
    /* JADX WARN: Path cross not found for [B:504:0x0f75, B:507:0x0f7b], limit reached: 298 */
    /* JADX WARN: Removed duplicated region for block: B:316:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x08fc  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0b0a  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0b0c  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0b22  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0bba  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0c60  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0cf9  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0d21  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0dc3  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0e28  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0e3a  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0f0a  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0f9b  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x1020  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x1051  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x1080  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x11cd  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x11e7  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x1267 A[Catch: Exception -> 0x127d, TRY_LEAVE, TryCatch #0 {Exception -> 0x127d, blocks: (B:542:0x125a, B:544:0x1267), top: B:587:0x125a }] */
    /* JADX WARN: Removed duplicated region for block: B:551:0x1280 A[Catch: Exception -> 0x12e6, TryCatch #3 {Exception -> 0x12e6, blocks: (B:548:0x1273, B:552:0x1297, B:554:0x12c0, B:555:0x12cf, B:551:0x1280), top: B:593:0x1273 }] */
    /* JADX WARN: Removed duplicated region for block: B:554:0x12c0 A[Catch: Exception -> 0x12e6, TryCatch #3 {Exception -> 0x12e6, blocks: (B:548:0x1273, B:552:0x1297, B:554:0x12c0, B:555:0x12cf, B:551:0x1280), top: B:593:0x1273 }] */
    /* JADX WARN: Removed duplicated region for block: B:555:0x12cf A[Catch: Exception -> 0x12e6, TRY_LEAVE, TryCatch #3 {Exception -> 0x12e6, blocks: (B:548:0x1273, B:552:0x1297, B:554:0x12c0, B:555:0x12cf, B:551:0x1280), top: B:593:0x1273 }] */
    /* JADX WARN: Removed duplicated region for block: B:563:0x135e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:532:0x11b0 -> B:533:0x11c5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2 r67, wq4.qz2 r68, long r69, wq4.oz2 r71, java.util.List r72, java.util.HashMap r73, kotlin.coroutines.Continuation r74) {
        /*
            Method dump skipped, instructions count: 5216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.b(com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2, wq4.qz2, long, wq4.oz2, java.util.List, java.util.HashMap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0014, code lost:
    
        if (r1.equals("text/javascript") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x001d, code lost:
    
        if (r1.equals("application/javascript") == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0032, code lost:
    
        if (r1.equals("application/x-javascript") == false) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 e(java.lang.String r1) {
        /*
            java.lang.String r0 = "contentType"
            kotlin.jvm.internal.o.g(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1347062799: goto L52;
                case -1082243251: goto L45;
                case -1004747231: goto L38;
                case -723118015: goto L2c;
                case 168355044: goto L20;
                case 1440428940: goto L17;
                case 2132236175: goto Ld;
                default: goto Lc;
            }
        Lc:
            goto L5e
        Ld:
            java.lang.String r0 = "text/javascript"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L35
            goto L5e
        L17:
            java.lang.String r0 = "application/javascript"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L35
            goto L5e
        L20:
            java.lang.String r0 = "application/wxprefetcher"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L29
            goto L5e
        L29:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88820i
            goto L60
        L2c:
            java.lang.String r0 = "application/x-javascript"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L35
            goto L5e
        L35:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88816e
            goto L60
        L38:
            java.lang.String r0 = "text/css"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L42
            goto L5e
        L42:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88817f
            goto L60
        L45:
            java.lang.String r0 = "text/html"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L4f
            goto L5e
        L4f:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88818g
            goto L60
        L52:
            java.lang.String r0 = "application/wspkg"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L5b
            goto L5e
        L5b:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88819h
            goto L60
        L5e:
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2 r1 = com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2.f88821m
        L60:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.e(java.lang.String):com.tencent.mm.plugin.brandservice.ui.timeline.preload.a2");
    }

    public static final a2 f(HashMap headers) {
        String str;
        kotlin.jvm.internal.o.g(headers, "headers");
        List list = (List) headers.get("content-type");
        if (list == null || (str = (String) ph5.n0.V(list)) == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        return e(lowerCase);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean g(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.g(java.lang.String):boolean");
    }

    public static void i(String url, String str, String str2, String str3, String str4, int i16, int i17, long j16, String str5, int i18, Object obj) {
        HashMap map;
        String appId = (i18 & 2) != 0 ? "" : str;
        String title = (i18 & 4) != 0 ? "" : str2;
        String desc = (i18 & 8) != 0 ? "" : str3;
        String from = (i18 & 16) != 0 ? "" : str4;
        int i19 = (i18 & 32) != 0 ? -1 : i16;
        int i26 = (i18 & 64) != 0 ? -1 : i17;
        long j17 = (i18 & 128) != 0 ? 1000L : j16;
        String str6 = (i18 & 256) != 0 ? null : str5;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(from, "from");
        kl1.b bVar = new kl1.b(url, appId, title, desc, from, i26, i19, 0, null, null, str6, y61.h.CTRL_INDEX, null);
        p2 p2Var = f89035a;
        String str7 = kl1.b.class.getCanonicalName() + "_addToPreload";
        synchronized (fa.f182084a) {
            map = fa.f182085b;
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) map.get(str7);
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            HashMap map2 = fa.f182086c;
            if (!map2.containsKey(str7)) {
                map2.put(str7, new LinkedList());
            }
            Object obj2 = map2.get(str7);
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type java.util.LinkedList<T of com.tencent.mm.sdk.platformtools.MMBatchRunKt.batchRun$lambda$1$lambda$0>");
            ((LinkedList) obj2).add(bVar);
        }
        map.put(str7, kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new f2(j17, str7, null, p2Var), 2, null));
    }

    public static final void j(long j16, List auths) {
        kotlin.jvm.internal.o.g(auths, "auths");
        if (auths.isEmpty()) {
            return;
        }
        y3 y3Var = fl1.u.f231307a;
        ((rd5.t0) rd5.t0.f344539d).b(new fl1.t(auths), "MicroMsg.WebPrefetcherUrlQueryManager");
        HashMap map = new HashMap();
        Iterator it = auths.iterator();
        while (it.hasNext()) {
            sj1.b0 b0Var = (sj1.b0) it.next();
            String url = b0Var.f356750a;
            kotlin.jvm.internal.o.f(url, "url");
            if (wk5.i0.w(url, "http", false)) {
                String strA = fl1.u.a(b0Var.f356750a);
                String strB = fl1.u.b(strA, b0Var);
                if (strA.length() > 0) {
                    if (strB.length() > 0) {
                        map.put(strA, strB);
                    }
                }
            }
        }
        p2 p2Var = f89035a;
        ArrayList arrayList = new ArrayList(ph5.d0.q(auths, 10));
        for (Iterator it5 = auths.iterator(); it5.hasNext(); it5 = it5) {
            sj1.b0 b0Var2 = (sj1.b0) it5.next();
            String url2 = b0Var2.f356750a;
            kotlin.jvm.internal.o.f(url2, "url");
            String str = b0Var2.f356754e;
            String str2 = str == null ? "" : str;
            String str3 = b0Var2.f356755f;
            String str4 = str3 == null ? "" : str3;
            String str5 = b0Var2.f356756g;
            String str6 = str5 == null ? "" : str5;
            String str7 = b0Var2.f356757h;
            arrayList.add(new kl1.b(url2, str2, str4, str6, str7 == null ? "" : str7, b0Var2.f356753d, b0Var2.f356752c, b0Var2.f356759j, null, b0Var2.f356758i, b0Var2.f356751b, 256, null));
        }
        p2Var.n(arrayList, j16, map);
    }

    public final jl1.d c(String url, fl1.o target) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(target, "target");
        lh4.b bVar = target.f231279c;
        kotlin.jvm.internal.o.d(bVar);
        jl1.d dVar = new jl1.d(url, bVar.O(target.d()));
        boolean zM = dVar.f280859b.m();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "fetchContent request savedFileExist: " + zM + ", eTag: " + target.i() + ", wxETag: " + target.v(), null);
        if (zM) {
            dVar.f280861d = target.i();
            dVar.f280862e = target.v();
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(lh4.a r18, wq4.kx6 r19, kotlin.coroutines.Continuation r20) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            th5.n r2 = new th5.n
            kotlin.coroutines.Continuation r3 = uh5.f.b(r20)
            r2.<init>(r3)
            wq4.mz2 r3 = r0.f298191b
            java.lang.String r3 = r3.f405266e
            java.lang.String r4 = "ManifestUrl"
            kotlin.jvm.internal.o.f(r3, r4)
            java.lang.String r3 = lh4.a0.a(r3)
            lh4.k r5 = lh4.y.I
            lh4.b r5 = lh4.y.Q
            boolean r6 = r5.M(r3)
            wq4.lz2 r7 = r0.f298190a
            wq4.mz2 r8 = r0.f298191b
            if (r6 != 0) goto La4
            com.tencent.mm.plugin.webview.core.p1 r6 = com.tencent.mm.plugin.webview.core.r1.f171936a
            boolean r6 = r6.a()
            if (r6 == 0) goto L78
            java.lang.String r6 = r8.f405266e
            kotlin.jvm.internal.o.f(r6, r4)
            java.lang.String r9 = "file://"
            r10 = 0
            boolean r6 = wk5.i0.w(r6, r9, r10)
            if (r6 == 0) goto L78
            java.lang.String r6 = r8.f405266e
            com.tencent.mm.vfs.r6 r9 = r5.O(r3)
            java.lang.String r9 = r9.o()
            long r9 = com.tencent.mm.vfs.w6.d(r6, r9, r10)
            java.lang.String r6 = r8.f405266e
            com.tencent.mm.vfs.r6 r11 = r5.O(r3)
            long r11 = r11.z()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r11)
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r13}
            java.lang.String r11 = "MicroMsg.WebPrefetcher"
            java.lang.String r12 = "fetchManifest from local file: %s, size: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r12, r6)
            r11 = 0
            int r6 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r6 <= 0) goto L78
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)
            r2.resumeWith(r0)
            goto Lc3
        L78:
            sj4.e r9 = sj4.e.f356835g
            sj4.f r10 = sj4.f.f356838e
            java.lang.String r11 = r7.f404521d
            int r12 = r1.f403590x
            int r13 = r0.f298193d
            int r14 = r0.f298194e
            java.lang.String r15 = ""
            java.lang.String r1 = r8.f405266e
            r16 = r1
            sj4.g.a(r9, r10, r11, r12, r13, r14, r15, r16)
            jl1.d r1 = new jl1.d
            java.lang.String r6 = r8.f405266e
            kotlin.jvm.internal.o.f(r6, r4)
            com.tencent.mm.vfs.r6 r4 = r5.O(r3)
            r1.<init>(r6, r4)
            com.tencent.mm.plugin.brandservice.ui.timeline.preload.e2 r4 = new com.tencent.mm.plugin.brandservice.ui.timeline.preload.e2
            r4.<init>(r0, r3, r2)
            il1.d.a(r1, r4)
            goto Lc3
        La4:
            sj4.e r5 = sj4.e.f356833e
            sj4.f r6 = sj4.f.f356838e
            java.lang.String r7 = r7.f404521d
            int r1 = r1.f403590x
            int r9 = r0.f298193d
            int r10 = r0.f298194e
            java.lang.String r11 = ""
            java.lang.String r12 = r8.f405266e
            r8 = r1
            sj4.g.a(r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = kotlin.Result.m311constructorimpl(r0)
            r2.resumeWith(r0)
        Lc3:
            java.lang.Object r0 = r2.a()
            uh5.a r1 = uh5.a.f373049d
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.d(lh4.a, wq4.kx6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final lh4.a h(String str, List list) {
        Uri uri = Uri.parse(str);
        lh4.a aVarC = lh4.y.I.c(uri.getHost());
        if (aVarC != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "matchManifest debug", null);
            return aVarC;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            lz2 lz2Var = (lz2) it.next();
            if (kotlin.jvm.internal.o.b(uri.getHost(), lz2Var.f404521d)) {
                LinkedList<mz2> ResInfos = lz2Var.f404523f;
                kotlin.jvm.internal.o.f(ResInfos, "ResInfos");
                for (mz2 mz2Var : ResInfos) {
                    String path = uri.getPath();
                    boolean z16 = false;
                    if (path != null) {
                        String Path = mz2Var.f405265d;
                        kotlin.jvm.internal.o.f(Path, "Path");
                        if (ue.e.d(path, Path, false, 2, null)) {
                            z16 = true;
                        }
                    }
                    if (z16) {
                        kotlin.jvm.internal.o.d(mz2Var);
                        return new lh4.a(lz2Var, mz2Var, null, 0, 0, false, null, 124, null);
                    }
                }
            }
        }
        return null;
    }

    public final void k(List list) {
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String host = Uri.parse((String) it.next()).getHost();
            if (host == null) {
                host = "";
            }
            arrayList.add(host);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            Object next = it5.next();
            String str = (String) next;
            kotlin.jvm.internal.o.d(str);
            if (!wk5.n0.K(str)) {
                com.tencent.mm.sdk.platformtools.d3 d3Var = rj1.f0.f346480g;
                if (!rj1.f0.f346482i.m(str)) {
                    z = true;
                }
            }
            if (z) {
                arrayList2.add(next);
            }
        }
        List listO = ph5.n0.O(arrayList2);
        if (listO.isEmpty()) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new g2(listO));
    }

    public final void l(long j16, String url, String prefetchUrl, String str, boolean z16, Map map, int i16, int i17, int i18, lh4.a aVar, boolean z17, boolean z18) {
        HashMap map2;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(prefetchUrl, "prefetchUrl");
        z1 z1Var = new z1(d.j(url), url, prefetchUrl, z16, map, 0, 32, null);
        String str2 = z1.class.getCanonicalName() + "_batch";
        synchronized (fa.f182084a) {
            map2 = fa.f182085b;
            kotlinx.coroutines.q2 q2Var = (kotlinx.coroutines.q2) map2.get(str2);
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            HashMap map3 = fa.f182086c;
            if (!map3.containsKey(str2)) {
                map3.put(str2, new LinkedList());
            }
            Object obj = map3.get(str2);
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type java.util.LinkedList<T of com.tencent.mm.sdk.platformtools.MMBatchRunKt.batchRun$lambda$1$lambda$0>");
            ((LinkedList) obj).add(z1Var);
        }
        map2.put(str2, kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new h2(50L, str2, null, str, aVar, z17, z18, i18, i16, i17, prefetchUrl, j16, url), 2, null));
    }

    public final void m(kx6 kx6Var) {
        String url = kx6Var.f403573d;
        kotlin.jvm.internal.o.f(url, "url");
        String webId = d.i(url, false);
        String str = kx6Var.f403589w;
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            fl1.q qVar = fl1.q.f231303a;
            String url2 = kx6Var.f403573d;
            kotlin.jvm.internal.o.f(url2, "url");
            kx6Var.f403589w = qVar.b(url2, kx6Var.f403591y, false);
        }
        String fullUrl = kx6Var.f403578i;
        kotlin.jvm.internal.o.f(fullUrl, "fullUrl");
        kx6Var.f403579m = d.i(fullUrl, true);
        String str2 = kx6Var.f403589w;
        kotlin.jvm.internal.o.g(webId, "webId");
        y3 y3Var = fl1.p.f231302b;
        ((r4) y3Var.i()).D(webId, kx6Var.toByteArray());
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (!z16 && !kotlin.jvm.internal.o.b(webId, str2)) {
            ((r4) y3Var.i()).A(str2, webId);
        }
        String url3 = kx6Var.f403573d;
        kotlin.jvm.internal.o.f(url3, "url");
        int i16 = kx6Var.f403590x;
        y3 y3Var2 = ml1.a.f305772a;
        ((r4) ml1.a.f305772a.i()).x(d.i(url3, false), i16);
        StringBuilder sb6 = new StringBuilder("save preauth webid:");
        sb6.append(webId);
        sb6.append(" bizId: ");
        sb6.append(kx6Var.f403579m);
        sb6.append(" prefetchId: ");
        sb6.append(kx6Var.f403589w);
        sb6.append(", prefetch:");
        sb6.append(kx6Var.f403580n);
        sb6.append(", authorized:");
        sb6.append(kx6Var.f403576g);
        sb6.append(", antispam:");
        sb6.append(kx6Var.f403575f);
        sb6.append(", lastModify:");
        sb6.append(kx6Var.f403574e);
        sb6.append(", appId: ");
        sb6.append(kx6Var.f403584r);
        sb6.append(", pkgFileKey: ");
        sb6.append(kx6Var.f403587u);
        sb6.append(", jsapiControlBytes: ");
        com.tencent.mm.protobuf.g gVar = kx6Var.f403586t;
        sb6.append(gVar != null ? Integer.valueOf(gVar.f181696a.length) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebPrefetcher", "save preauth url: %s", kx6Var.f403573d);
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x015d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(java.util.List r28, long r29, java.util.HashMap r31) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2.n(java.util.List, long, java.util.HashMap):void");
    }
}
