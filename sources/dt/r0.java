package dt;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r1 f215905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rs.b f215906e;

    public r0(r1 r1Var, rs.b bVar) {
        this.f215905d = r1Var;
        this.f215906e = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/appmsg/ui/item/RecordDetailOtherItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.p pVar = this.f215905d.f215908b;
        kotlin.jvm.internal.o.d(view);
        pVar.invoke(view, this.f215906e);
        ie0.a.h(this, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailOtherItemConvert$onBindContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
