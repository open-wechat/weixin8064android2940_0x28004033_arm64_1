package rz3;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.model.k6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRepostView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveRepostView f351198d;

    public j0(ImproveRepostView improveRepostView) {
        this.f351198d = improveRepostView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRepostView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/improve/view/ImproveRepostView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k6 k6VarYc = l4.yc();
        ImproveRepostView improveRepostView = this.f351198d;
        k6VarYc.b(improveRepostView.getContext());
        Context context = improveRepostView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        MvvmList mvvmListF3 = ((ImproveDataUIC) zVar.a((AppCompatActivity) context).a(ImproveDataUIC.class)).F3();
        SnsMethodCalculate.markStartTimeMs("access$getItem$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRepostView");
        pz3.a aVar = improveRepostView.f159267d;
        SnsMethodCalculate.markEndTimeMs("access$getItem$p", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRepostView");
        kotlin.jvm.internal.o.d(aVar);
        mvvmListF3.t(aVar);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/improve/view/ImproveRepostView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRepostView$1");
    }
}
