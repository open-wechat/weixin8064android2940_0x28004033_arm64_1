package uu3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b2 implements au3.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f375700a;

    public b2(View view) {
        this.f375700a = view;
    }

    @Override // au3.m
    public final au3.x a() {
        SnsMethodCalculate.markStartTimeMs("onGetJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$2");
        int i16 = au3.x.f9363a;
        SnsMethodCalculate.markStartTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        View view = this.f375700a;
        Object tag = view != null ? view.getTag(R.id.ptl) : null;
        au3.x xVar = tag instanceof au3.x ? (au3.x) tag : null;
        SnsMethodCalculate.markEndTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
        SnsMethodCalculate.markEndTimeMs("onGetJumpAnimInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$2");
        return xVar;
    }
}
