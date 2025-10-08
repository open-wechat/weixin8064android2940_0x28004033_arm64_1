package b45;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class l7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ o7 f12193d;

    public l7(o7 o7Var) {
        this.f12193d = o7Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/transmit/TodoIntroduceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.grouptodo.TodoIntroduceView", "click i know", null);
        o7 o7Var = this.f12193d;
        o7Var.dismiss();
        n7 n7Var = o7Var.f12239d;
        if (n7Var != null) {
            n7Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/ui/transmit/TodoIntroduceView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
