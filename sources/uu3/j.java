package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j implements au3.w {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f375846a;

    public j(o0 o0Var) {
        this.f375846a = o0Var;
    }

    @Override // au3.w
    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("seek", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1$seekable$1");
        o0 o0Var = this.f375846a;
        if (o0Var.B().b().getChildCount() > 0) {
            View childAt = o0Var.B().b().getChildAt(0);
            if (childAt instanceof OnlineVideoView) {
                ((OnlineVideoView) childAt).J(0, false);
                m2 m2Var = (m2) o0Var;
                m2Var.getClass();
                SnsMethodCalculate.markStartTimeMs("onVideoSeekToBegin", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
                com.tencent.mm.sdk.platformtools.m2.j("DynamicComponent", "the onVideoSeekToBegin is called, hasProcessOnVideoEnd is " + m2Var.L, null);
                m2Var.X();
                SnsMethodCalculate.markEndTimeMs("onVideoSeekToBegin", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent");
            }
        }
        SnsMethodCalculate.markEndTimeMs("seek", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$bindComponentModel$6$animInfo$1$seekable$1");
    }
}
