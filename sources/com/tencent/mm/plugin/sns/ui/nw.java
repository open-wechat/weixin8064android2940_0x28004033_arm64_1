package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class nw implements au3.x {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ qw f160054b;

    public nw(qw qwVar) {
        this.f160054b = qwVar;
    }

    @Override // au3.x
    public au3.u a() {
        SnsMethodCalculate.markStartTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        SnsMethodCalculate.markEndTimeMs("getBackAnimListener", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // au3.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String b() {
        /*
            r6 = this;
            java.lang.String r0 = "getSnsId"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "access$100"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.TimeLineAdView"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            com.tencent.mm.plugin.sns.ui.qw r4 = r6.f160054b
            java.lang.String r5 = r4.f160399c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            if (r5 == 0) goto L2f
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.String r5 = r4.f160399c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L26
            goto L2f
        L26:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            java.lang.String r4 = r4.f160399c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            goto L31
        L2f:
            java.lang.String r4 = ""
        L31:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.nw.b():java.lang.String");
    }

    @Override // au3.x
    public View c() {
        SnsMethodCalculate.markStartTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        SnsMethodCalculate.markEndTimeMs("getMainElement", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return null;
    }

    @Override // au3.x
    public au3.w d() {
        SnsMethodCalculate.markStartTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        SnsMethodCalculate.markEndTimeMs("getSeekable", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return null;
    }

    @Override // au3.x
    public List h() {
        SnsMethodCalculate.markStartTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        List listEmptyList = Collections.emptyList();
        SnsMethodCalculate.markEndTimeMs("getHideAnimElementList", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return listEmptyList;
    }

    @Override // au3.x
    public com.tencent.mm.plugin.sns.ui.listener.i i() {
        SnsMethodCalculate.markStartTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        com.tencent.mm.plugin.sns.ui.listener.i iVar = this.f160054b.f160398b;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.TimeLineAdView");
        SnsMethodCalculate.markEndTimeMs("getTimelineClickListener", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return iVar;
    }

    @Override // au3.x
    public List k() {
        SnsMethodCalculate.markStartTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        List listEmptyList = Collections.emptyList();
        SnsMethodCalculate.markEndTimeMs("getMainElementList", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return listEmptyList;
    }

    @Override // au3.x
    public int l() {
        SnsMethodCalculate.markStartTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        SnsMethodCalculate.markEndTimeMs("getTransitionAnimType", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$1");
        return 1;
    }
}
