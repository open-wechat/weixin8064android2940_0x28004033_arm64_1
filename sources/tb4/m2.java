package tb4;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q2 f363191d;

    /* renamed from: e */
    public final /* synthetic */ ui3.z f363192e;

    public m2(q2 q2Var, ui3.z zVar) {
        this.f363191d = q2Var;
        this.f363192e = zVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ui3.y yVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiVideoPlayStatusPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q2 q2Var = this.f363191d;
        if (q2Var.f363285i) {
            q2Var.A();
            yVar = ui3.y.f373233p1;
        } else {
            q2Var.B();
            yVar = ui3.y.f373236q1;
        }
        q2Var.f363286m = q2Var.f363285i;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_1_BOOLEAN", true);
        this.f363192e.l(yVar, bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiVideoPlayStatusPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
