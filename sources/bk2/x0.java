package bk2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f16808d;

    public x0(y0 y0Var) {
        this.f16808d = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplaySpeedPanelController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y0.N3(this.f16808d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplaySpeedPanelController$onViewMount$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
