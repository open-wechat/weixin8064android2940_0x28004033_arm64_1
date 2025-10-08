package cn2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g0 f25448d;

    public f0(g0 g0Var) {
        this.f25448d = g0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/RecordAudioPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        g0 g0Var = this.f25448d;
        if (g0Var.f25457n) {
            ui3.z.p(g0Var.f25451e, ui3.y.A2, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/RecordAudioPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
