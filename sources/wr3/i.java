package wr3;

import android.content.Context;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineCommentView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import vr3.r;

/* loaded from: classes4.dex */
public final class i extends e {

    /* renamed from: b */
    public final Context f416804b;

    /* renamed from: c */
    public final vr3.n f416805c;

    /* renamed from: d */
    public final r f416806d;

    /* renamed from: e */
    public final vr3.p f416807e;

    public i(Context mContext, vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mContext, "mContext");
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416804b = mContext;
        this.f416805c = mViewHolder;
        this.f416806d = mDataProvider;
        this.f416807e = mActionProvider;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        return "CommentElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0100  */
    @Override // wr3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wr3.i.d():void");
    }

    @Override // wr3.e
    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
    }

    public final BaseTimeLineItem.BaseViewHolder f(r rVar, vr3.n nVar) {
        SnsMethodCalculate.markStartTimeMs("buildHolder", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        h hVar = new h();
        ur3.b bVar = (ur3.b) rVar;
        hVar.timeLineObject = bVar.k();
        hVar.f159366g = bVar.c();
        SnsMethodCalculate.markStartTimeMs("getLikedFlag", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        vs vsVar = bVar.f375256b;
        int i16 = vsVar != null ? vsVar.f160859m : 0;
        SnsMethodCalculate.markEndTimeMs("getLikedFlag", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
        hVar.f159368h = i16;
        hVar.f159356b = bVar.m();
        hVar.f159360d = bVar.g();
        hVar.f159358c = bVar.e();
        TimelineCommentView timelineCommentViewE = nVar.e();
        hVar.Q = timelineCommentViewE != null ? timelineCommentViewE.getCommentLayout() : null;
        SnsMethodCalculate.markStartTimeMs("getItemRootView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        FrameLayout frameLayout = nVar.f385663a;
        SnsMethodCalculate.markEndTimeMs("getItemRootView", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        hVar.f159370i = frameLayout;
        hVar.isAd = true;
        SnsMethodCalculate.markEndTimeMs("buildHolder", "com.tencent.mm.plugin.sns.ad.improve.base.elements.CommentElement");
        return hVar;
    }
}
