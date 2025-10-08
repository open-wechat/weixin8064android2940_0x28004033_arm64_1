package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class y3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a4 f363372d;

    public y3(a4 a4Var) {
        this.f363372d = a4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/TrackDurationScalePlugin$setup$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a4 a4Var = this.f363372d;
        a4Var.f363035r = true;
        a4Var.f363026f.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/TrackDurationScalePlugin$setup$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
