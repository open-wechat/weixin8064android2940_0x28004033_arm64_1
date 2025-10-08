package s65;

import android.text.Editable;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f352549d;

    public l(h hVar) {
        this.f352549d = hVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/BaseDrawingView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h hVar = this.f352549d;
        if (hVar.getTextEditView().getVisibility() == 0) {
            qq4.q presenter = hVar.getPresenter();
            Editable text = hVar.f352472t.getText();
            int currentTextColor = hVar.f352472t.getCurrentTextColor();
            int iIntValue = hVar.f352473u.getCurMode() == 3 ? ((Integer) hVar.f352473u.getTag()).intValue() : 0;
            qq4.n nVar = (qq4.n) presenter;
            nVar.getClass();
            if (text != null) {
                nVar.r(text.toString(), currentTextColor, iIntValue, "");
            }
        } else {
            vj.m6 m6Var = ((qq4.n) hVar.getPresenter()).f339133e;
            if (m6Var != null) {
                m6Var.onFinish();
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/BaseDrawingView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
