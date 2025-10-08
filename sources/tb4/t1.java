package tb4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d2 f363320d;

    public t1(d2 d2Var) {
        this.f363320d = d2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f363320d.A(!r7.f363071p);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditPostPreviewPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
