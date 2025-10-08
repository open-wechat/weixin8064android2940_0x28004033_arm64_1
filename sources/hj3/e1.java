package hj3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f262163d;

    public e1(f1 f1Var) {
        this.f262163d = f1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog$initNotifySnsBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f1 f1Var = this.f262163d;
        di5.a aVar = f1Var.f262173s;
        if (aVar != null) {
            aVar.invoke();
        }
        f1Var.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorMoreDialog$initNotifySnsBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
