package pi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class y2 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ e3 f327714d;

    public y2(e3 e3Var) {
        this.f327714d = e3Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        View viewA = this.f327714d.A();
        int i16 = ((qe0.c1) obj).f335851b ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewA, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoUndoPlugin$onAttach$4", "onChanged", "(Lcom/tencent/mm/improve_edit/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewA.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewA, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoUndoPlugin$onAttach$4", "onChanged", "(Lcom/tencent/mm/improve_edit/ViewState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
