package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class u1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d2 f363330d;

    public u1(d2 d2Var) {
        this.f363330d = d2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d2 d2Var = this.f363330d;
        d2Var.C();
        ((o9.i) ((oh5.n) d2Var.A).getValue()).show();
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
