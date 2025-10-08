package ki3;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class t3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u3 f290281d;

    public t3(u3 u3Var) {
        this.f290281d = u3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordFilterPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u3 u3Var = this.f290281d;
        boolean z16 = !u3Var.f290290g;
        u3Var.f290290g = z16;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_BEAUTIFY_ENABLE", z16);
        u3Var.f290288e.l(ui3.y.f373247u, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/RecordFilterPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
