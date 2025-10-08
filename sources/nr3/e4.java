package nr3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class e4 implements au3.x {

    /* renamed from: b, reason: collision with root package name */
    public final String f313605b;

    /* renamed from: c, reason: collision with root package name */
    public final int f313606c;

    /* renamed from: d, reason: collision with root package name */
    public final View f313607d;

    /* renamed from: e, reason: collision with root package name */
    public final List f313608e;

    /* renamed from: f, reason: collision with root package name */
    public final List f313609f;

    /* renamed from: g, reason: collision with root package name */
    public final au3.w f313610g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.plugin.sns.ui.listener.i f313611h;

    /* renamed from: i, reason: collision with root package name */
    public final au3.u f313612i;

    public e4(SnsInfo snsInfo, int i16, View view, List list, List list2, au3.w wVar, com.tencent.mm.plugin.sns.ui.listener.i iVar, au3.u uVar) {
        String snsId = snsInfo != null ? snsInfo.getSnsId() : null;
        this.f313605b = snsId == null ? "" : snsId;
        this.f313606c = i16;
        this.f313607d = view;
        this.f313608e = list;
        this.f313609f = list2;
        this.f313610g = wVar;
        this.f313611h = iVar;
        this.f313612i = uVar;
    }

    @Override // au3.x
    public au3.u a() {
        SnsMethodCalculate.markStartTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313612i;
    }

    @Override // au3.x
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313605b;
    }

    @Override // au3.x
    public View c() {
        SnsMethodCalculate.markStartTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313607d;
    }

    @Override // au3.x
    public au3.w d() {
        SnsMethodCalculate.markStartTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313610g;
    }

    @Override // au3.x
    public List h() {
        SnsMethodCalculate.markStartTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313609f;
    }

    @Override // au3.x
    public com.tencent.mm.plugin.sns.ui.listener.i i() {
        SnsMethodCalculate.markStartTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313611h;
    }

    @Override // au3.x
    public List k() {
        SnsMethodCalculate.markStartTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313608e;
    }

    @Override // au3.x
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        SnsMethodCalculate.markEndTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createAdLandingPageJumpAnimInfo$1");
        return this.f313606c;
    }
}
