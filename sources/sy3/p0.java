package sy3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f359628d;

    public p0(q0 q0Var) {
        this.f359628d = q0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC$onCreate$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/fake/SnsFakeVideoTitleBarUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$isPreview$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
        q0 q0Var = this.f359628d;
        boolean z16 = q0Var.f359629d;
        SnsMethodCalculate.markEndTimeMs("access$isPreview$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
        if (z16) {
            AppCompatActivity activity = q0Var.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) activity;
            SnsMethodCalculate.markStartTimeMs("access$isShowTitle$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
            boolean z17 = q0Var.f359630e;
            SnsMethodCalculate.markEndTimeMs("access$isShowTitle$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
            mMActivity.setTitleVisibility(z17 ? 8 : 0);
            SnsMethodCalculate.markStartTimeMs("access$isShowTitle$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
            boolean z18 = q0Var.f359630e;
            SnsMethodCalculate.markEndTimeMs("access$isShowTitle$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
            SnsMethodCalculate.markStartTimeMs("access$setShowTitle$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
            q0Var.f359630e = !z18;
            SnsMethodCalculate.markEndTimeMs("access$setShowTitle$p", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/fake/SnsFakeVideoTitleBarUIC$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC$onCreate$3");
    }
}
