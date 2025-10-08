package wu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class v implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f417516a;

    public v(View view) {
        this.f417516a = view;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$handleSlideJump$1");
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$handleSlideJump$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$handleSlideJump$1");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$handleSlideJump$1");
        return this.f417516a;
    }
}
