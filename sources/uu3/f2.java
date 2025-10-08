package uu3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public final class f2 implements com.tencent.mm.pluginsdk.ui.span.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f375787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f375788b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f375789c;

    public f2(WeakReference weakReference, SnsInfo snsInfo, int i16) {
        this.f375787a = weakReference;
        this.f375788b = snsInfo;
        this.f375789c = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a
    public final void a(int i16, int i17) {
        int i18 = this.f375789c;
        SnsInfo snsInfo = this.f375788b;
        SnsMethodCalculate.markStartTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$setNormalStyleText$1$1");
        try {
            mt3.a1 a1Var = (mt3.a1) this.f375787a.get();
            com.tencent.mm.sdk.platformtools.m2.j("AdTagClickableHelperInDynamicComponent", "In dynamicView, snsId = " + snsInfo.field_snsId + ", source = " + i18 + ", clickPos = " + i17, null);
            qu3.p0.b(i18, snsInfo, i17, a1Var);
        } catch (Throwable th6) {
            pw3.p.c("AdTagClickableHelperInDynamicComponent", th6);
            com.tencent.mm.sdk.platformtools.m2.e("AdTagClickableHelperInDynamicComponent", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.DynamicComponent$setNormalStyleText$1$1");
    }
}
