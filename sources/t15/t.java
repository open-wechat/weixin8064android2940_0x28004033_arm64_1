package t15;

import android.view.View;
import ie0.a;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c0 f360278d;

    public t(c0 c0Var) {
        this.f360278d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        a.b("com/tencent/mm/ui/matrix/MatrixOpenGLLeakResultUI$ResultViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f360278d;
        if (c0Var.f360253n) {
            c0Var.h().setVisibility(8);
            c0Var.k().setVisibility(8);
            c0Var.i().setVisibility(8);
            c0Var.j().setVisibility(8);
        } else {
            c0Var.h().setVisibility(0);
            c0Var.k().setVisibility(0);
            c0Var.i().setVisibility(0);
            c0Var.j().setVisibility(0);
        }
        c0Var.f360253n = !c0Var.f360253n;
        a.h(this, "com/tencent/mm/ui/matrix/MatrixOpenGLLeakResultUI$ResultViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
