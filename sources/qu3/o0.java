package qu3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o0 implements com.tencent.mm.pluginsdk.ui.span.a {

    /* renamed from: a, reason: collision with root package name */
    public final SnsInfo f340354a;

    /* renamed from: b, reason: collision with root package name */
    public final Activity f340355b;

    /* renamed from: c, reason: collision with root package name */
    public final int f340356c;

    public o0(SnsInfo snsInfo, Activity activity, int i16) {
        this.f340356c = 0;
        this.f340354a = snsInfo;
        this.f340355b = activity;
        this.f340356c = i16;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a
    public void a(int i16, int i17) {
        int i18 = this.f340356c;
        SnsMethodCalculate.markStartTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper$TimelineAdTagClickCallback");
        try {
        } catch (Throwable th6) {
            m2.e("AdTagClickableHelper", "doAdTagClick exp=" + th6.toString(), null);
        }
        if (i16 < 0) {
            m2.e("AdTagClickableHelper", "doAdTagClick, position < 0", null);
            SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper$TimelineAdTagClickCallback");
            return;
        }
        SnsInfo snsInfo = this.f340354a;
        if (snsInfo != null) {
            m2.j("AdTagClickableHelper", "doAdTagClick position=" + i16 + ", snsId=" + pw3.x0.t0(snsInfo.field_snsId) + ", source=" + i18 + ", clickPos=" + i17, null);
            p0.c(this.f340355b, i18, snsInfo, i17);
        } else {
            m2.e("AdTagClickableHelper", "doAdTagClick, snsInfo is null", null);
        }
        SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ad.timeline.helper.AdTagClickableHelper$TimelineAdTagClickCallback");
    }
}
