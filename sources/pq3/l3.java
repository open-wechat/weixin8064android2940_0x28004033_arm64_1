package pq3;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class l3 {

    /* renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f330006a = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));

    /* renamed from: b, reason: collision with root package name */
    public kotlinx.coroutines.q2 f330007b;

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.plugin.sns.storage.SnsInfo r10, int r11, android.content.Context r12) {
        /*
            r9 = this;
            java.lang.String r0 = "doChangeStar"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.SnsGalleryStarHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "snsInfo"
            kotlin.jvm.internal.o.g(r10, r2)
            java.lang.String r2 = "context"
            kotlin.jvm.internal.o.g(r12, r2)
            kotlinx.coroutines.q2 r2 = r9.f330007b
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L22
            kotlinx.coroutines.a r2 = (kotlinx.coroutines.a) r2
            boolean r2 = r2.a()
            if (r2 != r4) goto L22
            r2 = r4
            goto L23
        L22:
            r2 = r3
        L23:
            r5 = 0
            if (r2 == 0) goto L32
            java.lang.String r10 = "MicroMsg.SnsGalleryStarHelper"
            java.lang.String r11 = "the last job is no finish\uff0cignore"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r11, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L32:
            if (r11 != r4) goto L6f
            java.lang.String r2 = "getSnsFirstSettingShow"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r6)
            rg0.b0 r7 = rg0.j1.u()
            com.tencent.mm.storage.r2 r7 = r7.d()
            com.tencent.mm.storage.y2 r8 = com.tencent.mm.storage.y2.USERINFO_SNS_STAR_SETTING_TEACH_SHOW_INT
            int r7 = r7.r(r8, r3)
            if (r7 != 0) goto L4c
            r3 = r4
        L4c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "getSnsFirstSettingShow >> "
            r4.<init>(r7)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            java.lang.String r7 = "MicroMsg.SnsStarConfig"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r6)
            if (r3 == 0) goto L6f
            pq3.n4 r2 = pq3.n4.f330024a
            pq3.h3 r3 = new pq3.h3
            r3.<init>(r9, r10, r11, r12)
            r2.a(r12, r3)
            goto L72
        L6f:
            r9.b(r10, r11, r12)
        L72:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pq3.l3.a(com.tencent.mm.plugin.sns.storage.SnsInfo, int, android.content.Context):void");
    }

    public final void b(SnsInfo snsInfo, int i16, Context context) {
        SnsMethodCalculate.markStartTimeMs("doChangeStarInternal", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
        String snsId = snsInfo.getSnsId();
        long jN = com.tencent.mm.plugin.sns.storage.r2.n(snsId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsGalleryStarHelper", "feedId: " + snsId + ",, action: " + i16, null);
        this.f330007b = kotlinx.coroutines.l.d(this.f330006a, null, null, new k3(i16, jN, snsId, snsInfo, com.tencent.mm.ui.widget.dialog.r3.g(context, context.getString(R.string.f49006jf1), false, 0, null), context, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("doChangeStarInternal", "com.tencent.mm.plugin.sns.SnsGalleryStarHelper");
    }
}
