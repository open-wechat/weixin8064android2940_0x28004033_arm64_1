package pq3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final SnsCommentDetailUI f330032a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f330033b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f330034c;

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.q2 f330035d;

    /* renamed from: e, reason: collision with root package name */
    public o2 f330036e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f330037f;

    public p(SnsCommentDetailUI detailUI) {
        kotlin.jvm.internal.o.g(detailUI, "detailUI");
        this.f330032a = detailUI;
        this.f330033b = oh5.h.a(new o(this));
        this.f330034c = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.plugin.sns.storage.SnsInfo r10, int r11, int r12) {
        /*
            r9 = this;
            java.lang.String r0 = "doChangeStar"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.CommentDetailStarHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "snsInfo"
            kotlin.jvm.internal.o.g(r10, r2)
            kotlinx.coroutines.q2 r2 = r9.f330035d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L1d
            kotlinx.coroutines.a r2 = (kotlinx.coroutines.a) r2
            boolean r2 = r2.a()
            if (r2 != r4) goto L1d
            r2 = r4
            goto L1e
        L1d:
            r2 = r3
        L1e:
            r5 = 0
            if (r2 == 0) goto L2d
            java.lang.String r10 = "MicroMsg.CommentDetailStarHelper"
            java.lang.String r11 = "the last job is no finish\uff0cignore"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r11, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        L2d:
            if (r11 != r4) goto L6c
            java.lang.String r2 = "getSnsFirstSettingShow"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.ui.config.SnsStarConfig"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r6)
            rg0.b0 r7 = rg0.j1.u()
            com.tencent.mm.storage.r2 r7 = r7.d()
            com.tencent.mm.storage.y2 r8 = com.tencent.mm.storage.y2.USERINFO_SNS_STAR_SETTING_TEACH_SHOW_INT
            int r7 = r7.r(r8, r3)
            if (r7 != 0) goto L47
            r3 = r4
        L47:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r7 = "getSnsFirstSettingShow >> "
            r4.<init>(r7)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            java.lang.String r7 = "MicroMsg.SnsStarConfig"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r5)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r6)
            if (r3 == 0) goto L6c
            pq3.n4 r2 = pq3.n4.f330024a
            pq3.i r3 = new pq3.i
            r3.<init>(r9, r10, r11, r12)
            com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI r10 = r9.f330032a
            r2.a(r10, r3)
            goto L6f
        L6c:
            r9.b(r10, r11, r12)
        L6f:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pq3.p.a(com.tencent.mm.plugin.sns.storage.SnsInfo, int, int):void");
    }

    public final void b(SnsInfo snsInfo, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("doChangeStarInternal", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        String snsId = snsInfo.getSnsId();
        long jN = com.tencent.mm.plugin.sns.storage.r2.n(snsId);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommentDetailStarHelper", "feedId: " + pw3.x0.t0(jN) + ", action: " + i16, null);
        SnsCommentDetailUI snsCommentDetailUI = this.f330032a;
        this.f330035d = kotlinx.coroutines.l.d(this.f330034c, null, null, new l(i16, jN, snsId, snsInfo, com.tencent.mm.ui.widget.dialog.r3.g(snsCommentDetailUI, snsCommentDetailUI.getString(R.string.f49006jf1), false, 0, null), this, i17, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("doChangeStarInternal", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
    }

    public final SnsCommentDetailUI c() {
        SnsMethodCalculate.markStartTimeMs("getDetailUI", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        SnsMethodCalculate.markEndTimeMs("getDetailUI", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        return this.f330032a;
    }

    public final View d() {
        SnsMethodCalculate.markStartTimeMs("getStarIcon", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        Object value = this.f330033b.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getStarIcon", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        return view;
    }
}
