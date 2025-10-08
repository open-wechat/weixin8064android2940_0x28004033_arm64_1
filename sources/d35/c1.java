package d35;

import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d1 f207826d;

    public c1(d1 d1Var) {
        this.f207826d = d1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ft4.f stateCenter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/mvvm/uic/base/SelectContactBottomMenuUIC$updateBottomMenuVisible$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseMvvmActivity baseMvvmActivityC3 = this.f207826d.C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.v(new x25.c());
        }
        ie0.a.h(this, "com/tencent/mm/ui/mvvm/uic/base/SelectContactBottomMenuUIC$updateBottomMenuVisible$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
