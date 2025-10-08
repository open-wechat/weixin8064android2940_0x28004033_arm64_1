package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import wq4.q84;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\fB%\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\b\u000b\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/SnsTimelineImgBottomBar;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "clickCallback", "Loh5/f0;", "setLivePhotoTagClickCallback", "setCircleToSearchTagClickCallback", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class SnsTimelineImgBottomBar extends RelativeLayout {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f157743f = 0;

    /* renamed from: d, reason: collision with root package name */
    public final SnsLivePlayButton f157744d;

    /* renamed from: e, reason: collision with root package name */
    public final View f157745e;

    public SnsTimelineImgBottomBar(Context context) {
        super(context);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ecd, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.sgv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        SnsLivePlayButton snsLivePlayButton = (SnsLivePlayButton) viewFindViewById;
        this.f157744d = snsLivePlayButton;
        snsLivePlayButton.post(new xs(this));
        ((br.u) ((vj.w7) bv4.n0.c(vj.w7.class))).aa(snsLivePlayButton);
        View viewFindViewById2 = findViewById(R.id.sgu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f157745e = viewFindViewById2;
    }

    public final void a(q84 mediaObj, long j16) {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("setComponentVisible", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        q84 q84Var = mediaObj.X;
        SnsLivePlayButton snsLivePlayButton = this.f157744d;
        if (q84Var != null) {
            snsLivePlayButton.setVisibility(0);
        } else {
            snsLivePlayButton.setVisibility(8);
        }
        SnsInfo snsInfoE1 = com.tencent.mm.plugin.sns.model.l4.ic().e1(j16);
        Boolean boolValueOf = (snsInfoE1 == null || (timeLine = snsInfoE1.getTimeLine()) == null) ? null : Boolean.valueOf(timeLine.isExcerpt);
        View view = this.f157745e;
        int i16 = (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) || !((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(2, 1)) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsTimelineImgBottomBar", "setComponentVisible", "(Lcom/tencent/mm/protocal/protobuf/MediaObj;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/SnsTimelineImgBottomBar", "setComponentVisible", "(Lcom/tencent/mm/protocal/protobuf/MediaObj;J)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        setVisibility((snsLivePlayButton.getVisibility() == 0 || this.f157745e.getVisibility() == 0) ? 0 : 8);
        SnsMethodCalculate.markEndTimeMs("setComponentVisible", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
    }

    public final void setCircleToSearchTagClickCallback(View.OnClickListener clickCallback) {
        SnsMethodCalculate.markStartTimeMs("setCircleToSearchTagClickCallback", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        kotlin.jvm.internal.o.g(clickCallback, "clickCallback");
        View view = this.f157745e;
        if (view.getVisibility() == 0) {
            view.setOnClickListener(clickCallback);
        }
        SnsMethodCalculate.markEndTimeMs("setCircleToSearchTagClickCallback", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
    }

    public final void setLivePhotoTagClickCallback(View.OnClickListener clickCallback) {
        SnsMethodCalculate.markStartTimeMs("setLivePhotoTagClickCallback", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
        kotlin.jvm.internal.o.g(clickCallback, "clickCallback");
        SnsLivePlayButton snsLivePlayButton = this.f157744d;
        if (snsLivePlayButton.getVisibility() == 0) {
            snsLivePlayButton.setOnClickListener(new ys(this, clickCallback));
        }
        SnsMethodCalculate.markEndTimeMs("setLivePhotoTagClickCallback", "com.tencent.mm.plugin.sns.ui.SnsTimelineImgBottomBar");
    }

    public SnsTimelineImgBottomBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ecd, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.sgv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        SnsLivePlayButton snsLivePlayButton = (SnsLivePlayButton) viewFindViewById;
        this.f157744d = snsLivePlayButton;
        snsLivePlayButton.post(new xs(this));
        ((br.u) ((vj.w7) bv4.n0.c(vj.w7.class))).aa(snsLivePlayButton);
        View viewFindViewById2 = findViewById(R.id.sgu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f157745e = viewFindViewById2;
    }

    public SnsTimelineImgBottomBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ecd, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.sgv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        SnsLivePlayButton snsLivePlayButton = (SnsLivePlayButton) viewFindViewById;
        this.f157744d = snsLivePlayButton;
        snsLivePlayButton.post(new xs(this));
        ((br.u) ((vj.w7) bv4.n0.c(vj.w7.class))).aa(snsLivePlayButton);
        View viewFindViewById2 = findViewById(R.id.sgu);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f157745e = viewFindViewById2;
    }
}
