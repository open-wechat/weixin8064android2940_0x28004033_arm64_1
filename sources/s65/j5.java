package s65;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class j5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f352526d;

    public j5(q5 q5Var) {
        this.f352526d = q5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/StickerDrawingView$getTextEditView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f352526d.f();
        ie0.a.h(this, "com/tencent/mm/view/StickerDrawingView$getTextEditView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
