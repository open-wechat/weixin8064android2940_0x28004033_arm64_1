package kk3;

import com.tencent.mm.autogen.mmdata.rpt.MediaFileReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class k {

    /* renamed from: a */
    public static final k f290941a = new k();

    /* renamed from: b */
    public static final oh5.g f290942b = oh5.h.a(i.f290936d);

    /* renamed from: c */
    public static final ConcurrentHashMap f290943c = new ConcurrentHashMap();

    /* JADX WARN: Removed duplicated region for block: B:39:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r11, int r12, java.lang.String r13) {
        /*
            r10 = this;
            com.tencent.mm.autogen.mmdata.rpt.MediaFileReportStruct r0 = new com.tencent.mm.autogen.mmdata.rpt.MediaFileReportStruct
            r0.<init>()
            r0.f56241i = r12
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r2 = com.tencent.mm.vfs.z7.a(r11)
            r1.<init>(r2)
            java.lang.String r2 = r1.q()
            java.lang.String r3 = "MediaDirPath"
            r4 = 1
            java.lang.String r2 = r0.b(r3, r2, r4)
            r0.f56236d = r2
            java.lang.String r2 = r1.getName()
            java.lang.String r3 = "MediaFilePath"
            java.lang.String r2 = r0.b(r3, r2, r4)
            r0.f56237e = r2
            long r2 = r1.y()
            r0.f56239g = r2
            java.util.Date r2 = new java.util.Date
            long r5 = r1.y()
            r2.<init>(r5)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ModifiedTimeStr"
            java.lang.String r2 = r0.b(r3, r2, r4)
            r0.f56238f = r2
            boolean r2 = r1.w()
            if (r2 == 0) goto L73
            com.tencent.mm.vfs.r6[] r1 = r1.E()
            r2 = 0
            if (r1 == 0) goto L5c
            int r3 = r1.length
            if (r3 != 0) goto L56
            r3 = r4
            goto L57
        L56:
            r3 = r2
        L57:
            if (r3 == 0) goto L5a
            goto L5c
        L5a:
            r3 = r2
            goto L5d
        L5c:
            r3 = r4
        L5d:
            if (r3 != 0) goto L79
            kotlin.jvm.internal.o.d(r1)
            int r3 = r1.length
        L63:
            if (r2 >= r3) goto L79
            r5 = r1[r2]
            long r6 = r0.f56240h
            long r8 = r5.z()
            long r6 = r6 + r8
            r0.f56240h = r6
            int r2 = r2 + 1
            goto L63
        L73:
            long r1 = r1.z()
            r0.f56240h = r1
        L79:
            java.lang.String r1 = "SessionId"
            java.lang.String r1 = r0.b(r1, r13, r4)
            r0.f56242j = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "report type:"
            r1.<init>(r2)
            r1.append(r12)
            java.lang.String r2 = " path:"
            r1.append(r2)
            r1.append(r11)
            java.lang.String r2 = " modified time:"
            r1.append(r2)
            java.lang.String r2 = r0.f56238f
            r1.append(r2)
            java.lang.String r2 = " size:"
            r1.append(r2)
            long r2 = r0.f56240h
            r1.append(r2)
            java.lang.String r2 = " sessionId: "
            r1.append(r2)
            r1.append(r13)
            r13 = 32
            r1.append(r13)
            java.lang.String r13 = r1.toString()
            r1 = 0
            java.lang.String r2 = "MicroMsg.MediaFileReporter"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r13, r1)
            if (r12 != r4) goto Lc5
            r0.k()
            goto Lca
        Lc5:
            java.util.concurrent.ConcurrentHashMap r12 = kk3.k.f290943c
            r12.put(r11, r0)
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kk3.k.a(java.lang.String, int, java.lang.String):void");
    }

    public final r4 b() {
        return (r4) ((oh5.n) f290942b).getValue();
    }

    public final void c(String path, String sessionId) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_clean_report_enale, true)) {
            a(path, 2, sessionId);
        }
    }

    public final void d(String dir) {
        kotlin.jvm.internal.o.g(dir, "dir");
        m2.j("MicroMsg.MediaFileReporter", "registerDailyReport dir:".concat(dir), null);
        Set setV = b().v("MicroMsg.MediaFileReporter", new HashSet());
        setV.add(dir);
        b().B("MicroMsg.MediaFileReporter", setV);
        int i16 = 0;
        for (Object obj : setV) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            m2.j("MicroMsg.MediaFileReporter", "currernt register index:" + i16 + " dir:" + ((String) obj), null);
            i16 = i17;
        }
    }

    public final void e(String path, long j16) {
        kotlin.jvm.internal.o.g(path, "path");
        m2.j("MicroMsg.MediaFileReporter", "setDeleteCostTimeToReport >> " + path + ". " + j16, null);
        ConcurrentHashMap concurrentHashMap = f290943c;
        MediaFileReportStruct mediaFileReportStruct = (MediaFileReportStruct) concurrentHashMap.get(path);
        if (mediaFileReportStruct != null) {
            mediaFileReportStruct.f56243k = j16;
            mediaFileReportStruct.k();
        }
    }
}
