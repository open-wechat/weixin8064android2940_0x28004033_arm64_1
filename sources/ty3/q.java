package ty3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class q implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f368200d;

    public q(v vVar) {
        this.f368200d = vVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$1$onLongPress$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/flexible/FlexibleScaleUIC$onCreate$1$onLongPress$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        AppCompatActivity activity = this.f368200d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((j0) d05.z.f207384a.a(activity).a(j0.class)).D3();
        ie0.a.i(true, this, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleScaleUIC$onCreate$1$onLongPress$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        SnsMethodCalculate.markEndTimeMs("onLongClick", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleScaleUIC$onCreate$1$onLongPress$1");
        return true;
    }
}
