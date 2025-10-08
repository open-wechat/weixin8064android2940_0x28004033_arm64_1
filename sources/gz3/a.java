package gz3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsImproveCoverLayout f257173d;

    public a(SnsImproveCoverLayout snsImproveCoverLayout) {
        this.f257173d = snsImproveCoverLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/cover/SnsImproveCoverLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean zB = jw3.a.f284448a.b();
        SnsImproveCoverLayout snsImproveCoverLayout = this.f257173d;
        if (zB) {
            int i16 = SnsImproveCoverLayout.f159164i;
            SnsMethodCalculate.markStartTimeMs("access$changeCoverStage", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
            snsImproveCoverLayout.c();
            SnsMethodCalculate.markEndTimeMs("access$changeCoverStage", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
        } else {
            int i17 = SnsImproveCoverLayout.f159164i;
            SnsMethodCalculate.markStartTimeMs("access$legacyClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
            snsImproveCoverLayout.getClass();
            SnsMethodCalculate.markStartTimeMs("legacyClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
            e1.e(snsImproveCoverLayout.getContext(), "", new String[]{snsImproveCoverLayout.getContext().getString(R.string.jgq)}, null, "", new d(snsImproveCoverLayout));
            SnsMethodCalculate.markEndTimeMs("legacyClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
            SnsMethodCalculate.markEndTimeMs("access$legacyClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/cover/SnsImproveCoverLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$1");
    }
}
