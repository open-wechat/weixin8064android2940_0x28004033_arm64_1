package uz3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.span.a;
import com.tencent.mm.sdk.platformtools.m2;
import qu3.p0;

/* loaded from: classes4.dex */
public class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseTimeLineItem f377114a;

    public b(BaseTimeLineItem baseTimeLineItem) {
        this.f377114a = baseTimeLineItem;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a
    public void a(int i16, int i17) {
        BaseTimeLineItem baseTimeLineItem = this.f377114a;
        SnsMethodCalculate.markStartTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$4");
        try {
        } catch (Throwable th6) {
            m2.e("AdTagClickableHelper", th6.toString(), null);
        }
        if (i16 < 0) {
            m2.e("AdTagClickableHelper", "BaseTimeLineItem, position < 0", null);
            SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$4");
            return;
        }
        SnsInfo snsInfoI = baseTimeLineItem.f159344h.i(i16);
        if (snsInfoI != null) {
            m2.j("AdTagClickableHelper", "BaseTimeLineItem position = " + i16 + ", snsId = " + snsInfoI.field_snsId + ", source = SOURCE_TIMELINE , clickPos = " + i17, null);
            p0.c(baseTimeLineItem.f159342f, 0, snsInfoI, i17);
        } else {
            m2.e("AdTagClickableHelper", "BaseTimeLineItem, snsInfo is null", null);
        }
        SnsMethodCalculate.markEndTimeMs("doAdTagClick", "com.tencent.mm.plugin.sns.ui.item.BaseTimeLineItem$4");
    }
}
