package gz3;

import com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.c1;

/* loaded from: classes4.dex */
public final class d implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsImproveCoverLayout f257177a;

    public d(SnsImproveCoverLayout snsImproveCoverLayout) {
        this.f257177a = snsImproveCoverLayout;
    }

    @Override // tw4.c1
    public final void l(int i16) {
        di5.a legacyClickListener;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$legacyClick$1");
        if (i16 == 0 && (legacyClickListener = this.f257177a.getLegacyClickListener()) != null) {
            legacyClickListener.invoke();
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$legacyClick$1");
    }
}
