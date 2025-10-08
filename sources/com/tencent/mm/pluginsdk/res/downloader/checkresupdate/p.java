package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import wq4.ht5;
import wq4.lf5;
import wq4.qf5;
import wq4.rf5;

/* loaded from: classes8.dex */
public final class p {

    /* renamed from: c */
    public static boolean f179332c;

    /* renamed from: a */
    public final Set f179333a = Collections.newSetFromMap(new t0.b(c0.f179261c.length));

    /* renamed from: b */
    public final h0 f179334b = new h0();

    public p(c cVar) {
        e eVar = new e(this);
        com.tencent.mm.pluginsdk.res.downloader.model.l0 l0Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a;
        if (l0Var.f179387e) {
            com.tencent.mm.pluginsdk.res.downloader.model.s sVar = l0Var.f179385c;
            sVar.getClass();
            Objects.toString(eVar);
            synchronized (sVar.f179409c) {
                List linkedList = (List) sVar.f179408b.get(-1894509183);
                linkedList = linkedList == null ? new LinkedList() : linkedList;
                linkedList.add(eVar);
                sVar.f179408b.put(-1894509183, linkedList);
            }
        }
    }

    public static p c() {
        if (a3.q()) {
            return o.f179331a;
        }
        nh5.a.h("Inaccessible in child process.");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.pluginsdk.res.downloader.model.n0 r7) {
        /*
            r6 = this;
            java.lang.String r0 = r7.field_urlKey
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.h0 r0 = r6.f179334b
            r0.getClass()
            java.lang.String r1 = r7.field_urlKey
            boolean r1 = r0.d(r1)
            java.lang.String r2 = "URLKey(%s) is already decrypting, skip repeated task"
            java.lang.String r3 = "MicroMsg.ResDownloader.CheckResUpdate.DecryptExecutor"
            if (r1 == 0) goto L18
            r7 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r7)
            goto L67
        L18:
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a r7 = com.tencent.mm.pluginsdk.res.downloader.checkresupdate.a.b(r7)
            java.lang.String r1 = r7.f179233a
            boolean r4 = r0.d(r1)
            if (r4 == 0) goto L2c
            java.lang.Object[] r7 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r7)
            goto L67
        L2c:
            boolean r2 = r7.f179239g
            if (r2 == 0) goto L38
            int r4 = r7.f179236d
            int r5 = r7.f179242j
            if (r4 != r5) goto L38
            if (r5 >= 0) goto L3e
        L38:
            if (r2 != 0) goto L40
            boolean r2 = r7.f179240h
            if (r2 == 0) goto L40
        L3e:
            r2 = 1
            goto L41
        L40:
            r2 = 0
        L41:
            if (r2 != 0) goto L44
            goto L67
        L44:
            java.lang.Object[] r2 = new java.lang.Object[]{r1}
            java.lang.String r4 = "request#URLKey(%s) posted to decryptWorker"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            r0.f(r7)     // Catch: java.util.concurrent.RejectedExecutionException -> L51
            goto L67
        L51:
            r2 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2}
            java.lang.String r4 = "submitRequest(%s) get rejected[%s]"
            com.tencent.mm.sdk.platformtools.m2.e(r3, r4, r2)
            r0.a(r1)
            com.tencent.mm.pluginsdk.res.downloader.checkresupdate.g0 r0 = new com.tencent.mm.pluginsdk.res.downloader.checkresupdate.g0
            r0.<init>(r7)
            r0.run()
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.a(com.tencent.mm.pluginsdk.res.downloader.model.n0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b(int r12, int r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.b(int, int):java.lang.String");
    }

    public void d(int i16, int i17, int i18, boolean z16) {
        com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.d(new c(this, i16, i17, i18, z16));
    }

    public void e(int i16, lf5 lf5Var, boolean z16) {
        int i17;
        int i18;
        byte[] bArr;
        int i19;
        String str;
        String strC = c0.c(i16, lf5Var.f404023d);
        if (lf5Var.f404024e == null) {
            m2.e("MicroMsg.ResDownloader.CheckResUpdateHelper", "onReceiveCacheOperation(%s), resource.Info = null, return", strC);
            return;
        }
        Object[] objArr = new Object[9];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(lf5Var.f404023d);
        objArr[2] = Boolean.valueOf(z16);
        objArr[3] = Integer.valueOf(lf5Var.f404024e.f409025e);
        LinkedList linkedList = lf5Var.f404024e.f409028h;
        objArr[4] = linkedList == null ? "null" : String.valueOf(linkedList.size());
        objArr[5] = Integer.valueOf(lf5Var.f404027h);
        objArr[6] = lf5Var.f404028i;
        rf5 rf5Var = lf5Var.f404024e;
        objArr[7] = rf5Var.f409026f;
        objArr[8] = rf5Var.f409029i;
        m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "receive cache-op, urlKey = %d.%d,  fromNewXml = %b, file version = %d, eccSignatureList.size = %s, reportId = %s, sampleId = %s, url = %s, data = %s", objArr);
        LinkedList linkedList2 = lf5Var.f404024e.f409028h;
        if (linkedList2 != null) {
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                ht5 ht5Var = (ht5) it.next();
                m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "cache-op, sigInfo: version(%d), signature(%s) ", Integer.valueOf(ht5Var.f401036d), ht5Var.f401037e.i());
            }
        }
        e0.a(lf5Var.f404027h, 2L);
        if (!z16) {
            e0.a(lf5Var.f404027h, 1L);
        }
        int i26 = lf5Var.f404029m;
        if (i26 != 0 && i26 <= x8.i1()) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "recourse(%s) is expired before do download, expireTime = %d, fileVersion = %d", strC, Integer.valueOf(lf5Var.f404029m), Integer.valueOf(lf5Var.f404024e.f409025e));
            e0.a(lf5Var.f404027h, 14L);
            e0.a(lf5Var.f404027h, 44L);
            int i27 = lf5Var.f404023d;
            rf5 rf5Var2 = lf5Var.f404024e;
            e0.c(i16, i27, rf5Var2.f409026f, rf5Var2.f409025e, d0.FILE_EXPIRED, false, z16, false, lf5Var.f404028i);
            return;
        }
        if (x8.K0(lf5Var.f404024e.f409026f) && lf5Var.f404024e.f409029i == null) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "cache-op, invalid cache operation, url and data is null or nil, skip", null);
            return;
        }
        rf5 rf5Var3 = lf5Var.f404024e;
        String str2 = rf5Var3.f409026f;
        int i28 = lf5Var.f404023d;
        long j16 = lf5Var.f404029m;
        int i29 = rf5Var3.f409025e;
        String str3 = rf5Var3.f409024d;
        int i36 = rf5Var3.f409027g;
        boolean z17 = (i36 & 2) > 0;
        boolean z18 = (i36 & 1) > 0;
        long j17 = lf5Var.f404027h;
        String str4 = lf5Var.f404028i;
        int i37 = lf5Var.f404030n;
        int i38 = i37 > 0 ? i37 : 3;
        int i39 = lf5Var.f404031o;
        int i46 = lf5Var.f404032p;
        if (x8.L0(rf5Var3.f409028h)) {
            i17 = i39;
            i18 = 0;
            bArr = null;
        } else {
            i17 = i39;
            i18 = 0;
            bArr = ((ht5) lf5Var.f404024e.f409028h.get(0)).f401037e.f181696a;
        }
        qf5 qf5Var = lf5Var.f404025f;
        if (qf5Var == null || x8.K0(qf5Var.f408244e)) {
            i19 = i18;
            str = null;
        } else {
            qf5 qf5Var2 = lf5Var.f404025f;
            String str5 = qf5Var2.f408244e;
            i19 = qf5Var2.f408243d;
            str = str5;
        }
        com.tencent.mm.protobuf.g gVar = lf5Var.f404024e.f409029i;
        byte[] bArrG = (gVar == null || gVar.f181696a.length <= 0) ? null : gVar.g();
        z zVar = new z(str2, strC, i29, i46, i38, j16, str3, i16, i28, j17, str4, bArr, lf5Var.f404024e.f409030m, z17, z18, str, i19, i17, bArrG, r2.f409031n, z16, false, lf5Var.f404034r);
        zVar.toString();
        com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.d(new g(this, strC, zVar));
    }

    public void f(int i16, lf5 lf5Var, boolean z16, boolean z17) {
        String strC = c0.c(i16, lf5Var.f404023d);
        qf5 qf5Var = lf5Var.f404025f;
        if (qf5Var == null || x8.K0(qf5Var.f408244e)) {
            m2.e("MicroMsg.ResDownloader.CheckResUpdateHelper", "onReceiveDecryptOperation(), resource.Key invalid, resource=%d.%d", Integer.valueOf(i16), Integer.valueOf(lf5Var.f404023d));
            return;
        }
        m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "receive decrypt-op, fromNewXml(%b), %d.%d, key version (%d)", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(lf5Var.f404023d), Integer.valueOf(lf5Var.f404025f.f408243d));
        String str = lf5Var.f404025f.f408244e;
        e0.a(lf5Var.f404027h, 4L);
        String str2 = lf5Var.f404024e.f409030m;
        qf5 qf5Var2 = lf5Var.f404025f;
        h hVar = new h(this, strC, str2, qf5Var2.f408244e, qf5Var2.f408243d, lf5Var.f404027h, lf5Var.f404028i, z17);
        if (z17) {
            hVar.run();
        } else {
            com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.d(hVar);
        }
    }

    public void g(int i16, lf5 lf5Var, boolean z16) {
        String strC = c0.c(i16, lf5Var.f404023d);
        if (lf5Var.f404024e == null) {
            m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "onReceiveDeleteOperation(), resource.Info = null", null);
            return;
        }
        m2.j("MicroMsg.ResDownloader.CheckResUpdateHelper", "receive delete-op, fromNewXml(%b), %d.%d, file version (%d)", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(lf5Var.f404023d), Integer.valueOf(lf5Var.f404024e.f409025e));
        e0.a(lf5Var.f404027h, 3L);
        com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.d(new f(this, strC, i16, lf5Var.f404023d, lf5Var.f404024e.f409025e, lf5Var.f404027h, lf5Var.f404028i, z16));
    }

    public void h(int i16, int i17, String str, int i18, String str2) {
        com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.d(new i(this, i16, i17, str, i18, str2));
    }

    public void i(int i16, int i17, int i18, boolean z16) {
        q3 q3Var = com.tencent.mm.pluginsdk.res.downloader.model.j0.f179380a.f179386d;
        if (q3Var == null) {
            m2.f("MicroMsg.ResDownloader.CheckResUpdateHelper", "sendEventPreOperation: get null eventThread ", null);
        } else {
            q3Var.post(new b(this, i18, i16, i17, z16));
        }
    }
}
