package ia4;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l0 f268952d;

    public f0(l0 l0Var) {
        this.f268952d = l0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l0 l0Var = this.f268952d;
        if (l0Var.f268987z) {
            l0Var.B = m.f268989e;
            l0Var.E(false);
            l0.A(l0Var, true);
            ImageView imageView = l0Var.f268977r;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.o2);
            }
        } else {
            l0Var.B = m.f268990f;
            l0Var.E(true);
            l0.A(l0Var, false);
            ImageView imageView2 = l0Var.f268977r;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.o1);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/transvoice/ui/TransVoiceDialog$init$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
