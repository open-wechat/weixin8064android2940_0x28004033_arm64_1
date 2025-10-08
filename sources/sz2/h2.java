package sz2;

import android.view.View;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n2 f359882d;

    public h2(n2 n2Var) {
        this.f359882d = n2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ft4.f stateCenter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/uic/SelectLabelFooterViewUIC$initFooterView$2$view$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseMvvmActivity baseMvvmActivityC3 = this.f359882d.C3();
        if (baseMvvmActivityC3 != null && (stateCenter = baseMvvmActivityC3.getStateCenter()) != null) {
            stateCenter.v(new x25.e());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/uic/SelectLabelFooterViewUIC$initFooterView$2$view$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
