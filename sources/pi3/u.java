package pi3;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ y f327690d;

    public u(y yVar) {
        this.f327690d = yVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        int i16;
        y yVar = this.f327690d;
        Object value = ((oh5.n) yVar.f327706g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        if (((qe0.o) obj).f335922b) {
            yi3.h hVar = yi3.h.f437076a;
            yi3.h.c(hVar, "KEY_CLICK_DOODLE_COUNT_INT", 0, 2, null);
            hVar.b(7);
            if (yVar.f327709m.f337465f == -1) {
                RecyclerView recyclerViewA = yVar.A();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(recyclerViewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "Undefined", "scrollToPosition", "(I)V");
                recyclerViewA.Z0(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(recyclerViewA, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "Undefined", "scrollToPosition", "(I)V");
            }
            i16 = 0;
        } else {
            i16 = 4;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
