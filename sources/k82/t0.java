package k82;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f287240d;

    public t0(e1 e1Var) {
        this.f287240d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$contentRootEntrance$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e1 e1Var = this.f287240d;
        ViewGroup viewGroup = e1Var.f287143j;
        z52.h hVar = e1Var.f287141h;
        if (viewGroup != null && hVar != null) {
            e1Var.f();
            di5.p pVar = e1Var.f287137d;
            if (pVar != null) {
                pVar.invoke(viewGroup, hVar);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftSkinSelectPanelWidget$contentRootEntrance$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
