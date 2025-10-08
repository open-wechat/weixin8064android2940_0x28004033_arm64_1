package eb3;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f220137d;

    public u(w wVar) {
        this.f220137d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f220137d;
        di5.p pVar = wVar.f220141p;
        Iterator it = wVar.f220140o.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((xa3.b) next).f421871a, wVar.f220143r)) {
                    break;
                }
            }
        }
        pVar.invoke(next, Boolean.TRUE);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
