package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f215850d;

    /* renamed from: e */
    public final /* synthetic */ rs.b f215851e;

    public c0(d0 d0Var, rs.b bVar) {
        this.f215850d = d0Var;
        this.f215851e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailImgItemConvert$onBindContainerView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f215850d.o(view, this.f215851e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailImgItemConvert$onBindContainerView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
