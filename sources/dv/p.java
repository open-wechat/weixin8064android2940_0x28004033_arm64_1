package dv;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class p {

    /* renamed from: a */
    public static final p f216225a = new p();

    /* renamed from: b */
    public static final Map f216226b = new LinkedHashMap();

    /* renamed from: c */
    public static final Map f216227c = new LinkedHashMap();

    /* renamed from: d */
    public static final String f216228d = q7.b("bizcache") + "/media_tmp/";

    /* JADX WARN: Removed duplicated region for block: B:47:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r9, java.lang.String r10) {
        /*
            r8 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.o.g(r9, r0)
            java.lang.String r0 = "postPathName"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.String r0 = "compress: path:"
            java.lang.String r0 = r0.concat(r9)
            java.lang.String r1 = "MicroMsg.BizSelectPhotoCompressHelper"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.util.Map r0 = dv.p.f216226b
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L7c
            java.lang.String r3 = "compress: preCompressFile hit: "
            java.lang.String r3 = r3.concat(r0)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            boolean r3 = com.tencent.mm.vfs.w6.k(r0)
            if (r3 == 0) goto L7c
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = dv.p.f216228d
            r3.append(r4)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            boolean r3 = kotlin.jvm.internal.o.b(r0, r3)
            if (r3 == 0) goto L50
            java.lang.String r9 = "compress: just return"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r9, r2)
            return
        L50:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r4)
            r3.append(r10)
            java.lang.String r3 = r3.toString()
            r4 = 0
            long r3 = com.tencent.mm.vfs.w6.d(r0, r3, r4)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "compress: result len: "
            r0.<init>(r5)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L7c
            return
        L7c:
            qy1.d r0 = qy1.d.g()
            com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseMaxShort r1 = new com.tencent.mm.repairer.config.newlife.RepairerConfigNewLifePostUseMaxShort
            r1.<init>()
            int r0 = r0.c(r1)
            if (r0 == 0) goto L98
            r1 = 1
            if (r0 == r1) goto L95
            r1 = 2
            if (r0 == r1) goto L92
            goto L98
        L92:
            r0 = 2160(0x870, float:3.027E-42)
            goto L9a
        L95:
            r0 = 1440(0x5a0, float:2.018E-42)
            goto L9a
        L98:
            r0 = 1080(0x438, float:1.513E-42)
        L9a:
            r6 = r0
            java.lang.Class<r90.t4> r0 = r90.t4.class
            bv4.m r0 = bv4.n0.c(r0)
            r90.t4 r0 = (r90.t4) r0
            java.lang.String r1 = dv.p.f216228d
            r4 = 0
            r5 = 0
            q90.b5 r0 = (q90.b5) r0
            r0.getClass()
            java.lang.String r0 = "createPic"
            java.lang.String r7 = "com.tencent.mm.feature.sns.SnsUtilService"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r7)
            r2 = r9
            r3 = r10
            com.tencent.mm.plugin.sns.storage.h2.d1(r1, r2, r3, r4, r5, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dv.p.a(java.lang.String, java.lang.String):void");
    }

    public final String b(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        Map map = f216227c;
        String str = (String) ((LinkedHashMap) map).get(path);
        if (str != null) {
            return str;
        }
        String strQ = w6.q(path);
        kotlin.jvm.internal.o.d(strQ);
        map.put(path, strQ);
        return strQ;
    }
}
