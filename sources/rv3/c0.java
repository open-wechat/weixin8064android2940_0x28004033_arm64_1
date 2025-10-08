package rv3;

import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class c0 implements au3.x {

    /* renamed from: b */
    public final String f350055b;

    /* renamed from: c */
    public final int f350056c;

    /* renamed from: d */
    public final com.tencent.mm.plugin.sns.ui.listener.i f350057d;

    public c0(SnsInfo snsInfo, f0 f0Var) {
        String snsId = snsInfo.getSnsId();
        this.f350055b = snsId == null ? "" : snsId;
        this.f350056c = 1;
        f0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getClickListener", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        SnsMethodCalculate.markEndTimeMs("getClickListener", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent");
        this.f350057d = f0Var.f350071t;
    }

    @Override // au3.x
    public au3.u a() {
        SnsMethodCalculate.markStartTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return null;
    }

    @Override // au3.x
    public String b() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return this.f350055b;
    }

    @Override // au3.x
    public View c() {
        SnsMethodCalculate.markStartTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return null;
    }

    @Override // au3.x
    public au3.w d() {
        SnsMethodCalculate.markStartTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return null;
    }

    @Override // au3.x
    public List h() {
        SnsMethodCalculate.markStartTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return null;
    }

    @Override // au3.x
    public com.tencent.mm.plugin.sns.ui.listener.i i() {
        SnsMethodCalculate.markStartTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return this.f350057d;
    }

    @Override // au3.x
    public List k() {
        SnsMethodCalculate.markStartTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return null;
    }

    @Override // au3.x
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        SnsMethodCalculate.markEndTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdHotDiscussedBarComponent$setClickEvent$animInfo$1");
        return this.f350056c;
    }
}
