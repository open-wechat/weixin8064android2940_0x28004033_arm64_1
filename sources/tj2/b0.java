package tj2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f364991d;

    public b0(d0 d0Var) {
        this.f364991d = d0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/question/QASwitchSceneWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        d0 d0Var = this.f364991d;
        int i16 = d0Var.f365008o == 2 ? 1 : 2;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        d0Var.f365008o = i16;
        d0Var.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/question/QASwitchSceneWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
