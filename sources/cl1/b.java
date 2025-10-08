package cl1;

import android.view.View;
import java.util.ArrayList;
import tw4.h4;
import tw4.t4;

/* loaded from: classes6.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f24613d;

    /* renamed from: e */
    public final /* synthetic */ h4 f24614e;

    /* renamed from: f */
    public final /* synthetic */ int f24615f;

    public b(c cVar, h4 h4Var, int i16) {
        this.f24613d = cVar;
        this.f24614e = h4Var;
        this.f24615f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/util/BizCustomBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t4 t4Var = this.f24613d.f24617e;
        if (t4Var != null) {
            t4Var.onMMMenuItemSelected(this.f24614e, this.f24615f);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/brandservice/ui/util/BizCustomBottomSheet$RecycleViewAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
