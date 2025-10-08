package cb1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f21518d;

    public d1(r1 r1Var) {
        this.f21518d = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/capsulebar/CapsuleTipsAnimator$animateShowIndeed$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f21518d.f21661g;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/capsulebar/CapsuleTipsAnimator$animateShowIndeed$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
