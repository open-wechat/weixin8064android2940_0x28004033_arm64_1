package pi3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ y f327682d;

    public t(y yVar) {
        this.f327682d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        y yVar = this.f327682d;
        qe0.e eVarG3 = yVar.B().G3();
        qe0.h hVar = qe0.h.f335880f;
        if (eVarG3.f335863a == hVar) {
            yVar.B().P3(yVar.f327710n);
        } else {
            yVar.B().P3(new qe0.e(hVar, 0, 0, 6, null));
        }
        yi3.h.c(yi3.h.f437076a, "KEY_CLICK_PEN_ERASER", 0, 2, null);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/improve_photo/ImproveEditPhotoBrushPlugin$initLogic$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
