package aw3;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public class y extends ViewOutlineProvider {

    /* renamed from: a */
    public final /* synthetic */ TwistRoateCardsView f10188a;

    public y(TwistRoateCardsView twistRoateCardsView) {
        this.f10188a = twistRoateCardsView;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        SnsMethodCalculate.markStartTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$1");
        HashMap map = TwistRoateCardsView.f154163y;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        TwistRoateCardsView twistRoateCardsView = this.f10188a;
        int i16 = twistRoateCardsView.f154168h;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        int i17 = twistRoateCardsView.f154169i;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        int i18 = twistRoateCardsView.f154171n;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        outline.setRoundRect(0, 0, i16, i17, i18);
        SnsMethodCalculate.markEndTimeMs("getOutline", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$1");
    }
}
