package eb3;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f220136d;

    public t(w wVar) {
        this.f220136d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object next;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f220136d;
        di5.l lVar = wVar.f220142q;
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
        lVar.invoke(next);
        wVar.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
