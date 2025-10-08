package fz3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f234401a = new f();

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r10 = this;
            java.lang.String r0 = "enableSnsVideoImproveQuality"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            fz3.d r2 = fz3.d.f234378a
            wq4.kx5 r2 = r2.l()
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L17
            int r2 = r2.f403571v
            if (r2 != r3) goto L17
            r2 = r3
            goto L18
        L17:
            r2 = r4
        L18:
            r5 = 0
            java.lang.String r6 = "MicroMsg.SnsVideoConfig"
            if (r2 == 0) goto L26
            java.lang.String r2 = "enableSnsVideoImproveQuality >> server close hd video"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        L26:
            qy1.d r2 = qy1.d.g()
            com.tencent.mm.plugin.sns.config.RCSnsVideoImproveQualityConfig r7 = new com.tencent.mm.plugin.sns.config.RCSnsVideoImproveQualityConfig
            r7.<init>()
            int r2 = r2.c(r7)
            if (r2 <= 0) goto L6f
            java.lang.String r2 = "getSnsAlbumImproveVideoEditParams"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.Class<iw1.e0> r7 = iw1.e0.class
            bv4.m r7 = bv4.n0.c(r7)
            iw1.e0 r7 = (iw1.e0) r7
            iw1.c0 r8 = iw1.c0.clicfg_sns_video_improve_album_param
            oy1.e r7 = (oy1.e) r7
            java.lang.String r9 = ""
            java.lang.String r7 = r7.Fa(r8, r9, r3)
            java.lang.String r8 = "getExpt(...)"
            kotlin.jvm.internal.o.f(r7, r8)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            int r2 = r7.length()
            if (r2 <= 0) goto L5c
            r2 = r3
            goto L5d
        L5c:
            r2 = r4
        L5d:
            if (r2 == 0) goto L6f
            java.lang.String r2 = r10.b()
            int r2 = r2.length()
            if (r2 <= 0) goto L6b
            r2 = r3
            goto L6c
        L6b:
            r2 = r4
        L6c:
            if (r2 == 0) goto L6f
            goto L70
        L6f:
            r3 = r4
        L70:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "enableSnsVideoImproveQuality >> "
            r2.<init>(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: fz3.f.a():boolean");
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getSnsVideoMultiSpecMappingJsonConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(c0.clicfg_sns_video_multi_spec, "", true);
        o.f(strFa, "getExpt(...)");
        SnsMethodCalculate.markEndTimeMs("getSnsVideoMultiSpecMappingJsonConfig", "com.tencent.mm.plugin.sns.ui.improve.config.SnsVideoConfig");
        return strFa;
    }
}
