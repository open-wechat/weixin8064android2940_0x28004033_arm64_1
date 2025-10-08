package xq0;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class y9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ z9 f426858d;

    public y9(z9 z9Var) {
        this.f426858d = z9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapterWithEmptyTemplate$bindEmptyTemplate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f426858d.f426873i;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingTemplateAdapterWithEmptyTemplate$bindEmptyTemplate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
