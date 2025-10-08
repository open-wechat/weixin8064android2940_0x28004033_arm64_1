package s65;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f352556d;

    public m(h hVar) {
        this.f352556d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/BaseDrawingView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f352556d;
        if (hVar.getTextEditView().getVisibility() == 0) {
            ((qq4.n) hVar.getPresenter()).n();
        } else {
            vj.m6 m6Var = ((qq4.n) hVar.getPresenter()).f339133e;
            if (m6Var != null) {
                m6Var.g5();
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/BaseDrawingView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
