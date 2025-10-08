package op1;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f321334d;

    public z(b0 b0Var) {
        this.f321334d = b0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorVoiceItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f321334d;
        qp1.n nVar = b0Var.G;
        if (nVar != null && nVar.f338735w.booleanValue()) {
            b0Var.G.f338736x = Boolean.TRUE;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/component/editor/adapter/itemholder/EditorVoiceItemHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
