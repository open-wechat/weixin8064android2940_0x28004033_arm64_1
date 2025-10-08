package wu3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;
import mx3.k1;
import mx3.l1;
import wq4.q84;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: g */
    public static final k f417450g = new k(null);

    /* renamed from: a */
    public String f417451a;

    /* renamed from: b */
    public String f417452b;

    /* renamed from: c */
    public boolean f417453c;

    @k1(resType = 2)
    private String charmImageUrl;

    /* renamed from: d */
    public int f417454d;

    /* renamed from: e */
    public boolean f417455e;

    /* renamed from: f */
    public l f417456f;

    @l1
    public List<q> itemList;

    @k1(resType = 5)
    private AdClickActionInfo slideActionInfo;

    @k1
    private uq3.r slidePagInfo;

    @k1
    private uq3.r themePagInfo;

    @k1
    private uq3.r themePagInfoLowQuality;

    /* JADX WARN: Removed duplicated region for block: B:47:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(mt3.q r6, wu3.m r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "checkSetH265"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r2)
            if (r6 != 0) goto L12
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
            goto L4e
        L12:
            if (r7 != 0) goto L18
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
            goto L4e
        L18:
            java.util.List r7 = r7.c()
            java.util.Iterator r7 = r7.iterator()
        L20:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L4b
            java.lang.Object r3 = r7.next()
            wu3.q r3 = (wu3.q) r3
            if (r3 == 0) goto L36
            boolean r4 = r3.c()
            r5 = 1
            if (r4 != r5) goto L36
            goto L37
        L36:
            r5 = 0
        L37:
            if (r5 == 0) goto L20
            if (r3 == 0) goto L40
            wq4.q84 r4 = r3.b()
            goto L41
        L40:
            r4 = 0
        L41:
            if (r4 == 0) goto L20
            wq4.q84 r3 = r3.b()
            nr3.e0.c(r6, r3, r8)
            goto L20
        L4b:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r2)
        L4e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.m.a(mt3.q, wu3.m, java.lang.String):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:141|142|(2:226|144)(2:145|(1:147)(3:158|165|(3:174|175|(1:233)(1:225))(4:171|(1:173)(0)|175|(0)(0))))|148|149|(1:151)|230|152|(1:154)|155|(4:167|174|175|(0)(0))(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0156, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x038d A[LOOP:0: B:123:0x004a->B:225:0x038d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x01a0 A[EDGE_INSN: B:233:0x01a0->B:177:0x01a0 BREAK  A[LOOP:0: B:123:0x004a->B:225:0x038d], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final wu3.m j(java.util.Map r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.m.j(java.util.Map, java.lang.String):wu3.m");
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getCharmImageUrl", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        String str = this.charmImageUrl;
        SnsMethodCalculate.markEndTimeMs("getCharmImageUrl", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        return str;
    }

    public final List c() {
        SnsMethodCalculate.markStartTimeMs("getItemList", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        List<q> list = this.itemList;
        if (list != null) {
            SnsMethodCalculate.markEndTimeMs("getItemList", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
            return list;
        }
        kotlin.jvm.internal.o.o("itemList");
        throw null;
    }

    public final AdClickActionInfo d() {
        SnsMethodCalculate.markStartTimeMs("getSlideActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        AdClickActionInfo adClickActionInfo = this.slideActionInfo;
        SnsMethodCalculate.markEndTimeMs("getSlideActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        return adClickActionInfo;
    }

    public final uq3.r e() {
        SnsMethodCalculate.markStartTimeMs("getSlidePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        uq3.r rVar = this.slidePagInfo;
        SnsMethodCalculate.markEndTimeMs("getSlidePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        return rVar;
    }

    public final q84 f() {
        SnsMethodCalculate.markStartTimeMs("getSplashCardMedia", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        l lVar = this.f417456f;
        q84 q84VarA = lVar != null ? lVar.a() : null;
        SnsMethodCalculate.markEndTimeMs("getSplashCardMedia", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        return q84VarA;
    }

    public final uq3.r g() {
        SnsMethodCalculate.markStartTimeMs("getThemePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        uq3.r rVar = this.themePagInfo;
        SnsMethodCalculate.markEndTimeMs("getThemePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        return rVar;
    }

    public final uq3.r h() {
        SnsMethodCalculate.markStartTimeMs("getThemePagInfoLowQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        uq3.r rVar = this.themePagInfoLowQuality;
        SnsMethodCalculate.markEndTimeMs("getThemePagInfoLowQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        return rVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean i() {
        /*
            r4 = this;
            java.lang.String r0 = "isValid"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo r2 = r4.slideActionInfo
            if (r2 == 0) goto L19
            java.util.List r2 = r4.c()
            boolean r2 = r2.isEmpty()
            r3 = 1
            r2 = r2 ^ r3
            if (r2 == 0) goto L19
            goto L1a
        L19:
            r3 = 0
        L1a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.m.i():boolean");
    }

    public final void k(String str) {
        SnsMethodCalculate.markStartTimeMs("setCharmImageUrl", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        this.charmImageUrl = str;
        SnsMethodCalculate.markEndTimeMs("setCharmImageUrl", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
    }

    public final void l(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("setSlideActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        this.slideActionInfo = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setSlideActionInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
    }

    public final void m(uq3.r rVar) {
        SnsMethodCalculate.markStartTimeMs("setSlidePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        this.slidePagInfo = rVar;
        SnsMethodCalculate.markEndTimeMs("setSlidePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
    }

    public final void n(uq3.r rVar) {
        SnsMethodCalculate.markStartTimeMs("setThemePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        this.themePagInfo = rVar;
        SnsMethodCalculate.markEndTimeMs("setThemePagInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
    }

    public final void o(uq3.r rVar) {
        SnsMethodCalculate.markStartTimeMs("setThemePagInfoLowQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
        this.themePagInfoLowQuality = rVar;
        SnsMethodCalculate.markEndTimeMs("setThemePagInfoLowQuality", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookCardInfo");
    }
}
