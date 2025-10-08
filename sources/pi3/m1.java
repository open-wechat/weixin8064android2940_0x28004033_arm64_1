package pi3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m1 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ q1 f327615d;

    public m1(q1 q1Var) {
        this.f327615d = q1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Object value = ((oh5.n) this.f327615d.f327642g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        int i16 = ((qe0.o) obj).f335922b ? 0 : 4;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoMosaicPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoMosaicPlugin$onAttach$1", "onChanged", "(Lcom/tencent/mm/improve_edit/FuncState;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
