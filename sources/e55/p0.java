package e55;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f218852d;

    public p0(c1 c1Var) {
        this.f218852d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$btnSmileyOrKeyboard$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f218852d;
        View view2 = c1Var.f218722d;
        if (view2 != null) {
            view2.performClick();
        }
        boolean z16 = !c1Var.f218725g;
        c1Var.f218725g = z16;
        if (z16) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageButton");
            ((WeImageButton) view).setImageResource(R.drawable.f38040o2);
        } else {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageButton");
            ((WeImageButton) view).setImageResource(R.raw.icons_outlined_emoji);
            c1.a(c1Var);
        }
        ie0.a.h(this, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$btnSmileyOrKeyboard$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
