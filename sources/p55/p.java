package p55;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f324485d;

    /* renamed from: e */
    public final /* synthetic */ ArrayList f324486e;

    /* renamed from: f */
    public final /* synthetic */ TextView f324487f;

    public p(w wVar, ArrayList arrayList, TextView textView) {
        this.f324485d = wVar;
        this.f324486e = arrayList;
        this.f324487f = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/pulldown/NestScrollBounceSettingDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f324485d;
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(wVar.getContext(), this.f324486e);
        b0Var.i(wVar.f324500t);
        b0Var.f198850t = new o(b0Var, this.f324487f, wVar);
        b0Var.l();
        ie0.a.h(this, "com/tencent/mm/ui/widget/pulldown/NestScrollBounceSettingDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
