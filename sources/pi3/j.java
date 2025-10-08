package pi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class j implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ o f327600d;

    public j(o oVar) {
        this.f327600d = oVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        View viewZ = this.f327600d.z();
        int i16 = ((qe0.o) obj).f335922b ? 4 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewZ, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBackPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewZ.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewZ, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBackPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
