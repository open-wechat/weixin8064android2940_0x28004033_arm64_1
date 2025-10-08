package uu3;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d2 implements au3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f375727a;

    public d2(View view) {
        this.f375727a = view;
    }

    @Override // au3.l
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$adClickActionHandler$1");
        SnsMethodCalculate.markEndTimeMs("onPrepareOpenCanvasAnim", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$adClickActionHandler$1");
    }

    @Override // au3.l
    public View b() {
        SnsMethodCalculate.markStartTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$adClickActionHandler$1");
        SnsMethodCalculate.markEndTimeMs("onGetAnimContentView", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$processGridElementContainer$1$adClickActionHandler$1");
        return this.f375727a;
    }
}
