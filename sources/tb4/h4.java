package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class h4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p4 f363128d;

    public h4(p4 p4Var) {
        this.f363128d = p4Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/VLogTrackEditPlugin$checkInit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p4 p4Var = this.f363128d;
        p4Var.f363269q = false;
        p4Var.f363261f.setShow(false);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/VLogTrackEditPlugin$checkInit$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
