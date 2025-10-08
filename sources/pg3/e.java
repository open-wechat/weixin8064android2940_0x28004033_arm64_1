package pg3;

import android.view.View;
import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f327103d;

    public e(f fVar) {
        this.f327103d = fVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/widget/BizProfileServiceInfoDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BizProfileServiceInfoDrawer bizProfileServiceInfoDrawerH = this.f327103d.h();
        if (bizProfileServiceInfoDrawerH.q()) {
            bizProfileServiceInfoDrawerH.n(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/widget/BizProfileServiceInfoDrawerBuilder$onBuildDrawerHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
