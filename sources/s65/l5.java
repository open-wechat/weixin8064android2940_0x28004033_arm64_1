package s65;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class l5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ q5 f352555d;

    public l5(q5 q5Var) {
        this.f352555d = q5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/StickerDrawingView$initBottomControlLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        nt0.p2 p2Var = nt0.p2.f314404q;
        q5 q5Var = this.f352555d;
        q5.e(q5Var, p2Var, false, 2, null);
        com.tencent.mm.sdk.platformtools.m2.j(q5Var.f352602x, "doOnDrawCancel: ", null);
        di5.a aVar = q5Var.E;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/view/StickerDrawingView$initBottomControlLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
