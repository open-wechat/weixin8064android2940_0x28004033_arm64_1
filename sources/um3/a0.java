package um3;

import android.view.View;
import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RtosWatchLoginUI f374337d;

    public a0(RtosWatchLoginUI rtosWatchLoginUI) {
        this.f374337d = rtosWatchLoginUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RtosWatchLoginUI.f149253J;
        this.f374337d.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/rtos/ui/RtosWatchLoginUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
