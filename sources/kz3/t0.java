package kz3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.i2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vk;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f294757d;

    public t0(u0 u0Var) {
        this.f294757d = u0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick$register$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveMusicClick$register$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        view.setTag(this.f294757d.n());
        SnsMethodCalculate.markStartTimeMs("clickMediaIcon", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        if (view.getTag() instanceof i2) {
            i2 i2Var = (i2) view.getTag();
            Context context = view.getContext();
            SnsMethodCalculate.markStartTimeMs("playMusic", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            vk.e(i2Var.f158742a, context, 0);
            SnsMethodCalculate.markEndTimeMs("playMusic", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
            SnsMethodCalculate.markEndTimeMs("clickMediaIcon", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        } else {
            SnsMethodCalculate.markEndTimeMs("clickMediaIcon", "com.tencent.mm.plugin.sns.ui.TimeLineClickEvent");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/item/click/ImproveMusicClick$register$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveMusicClick$register$1");
    }
}
