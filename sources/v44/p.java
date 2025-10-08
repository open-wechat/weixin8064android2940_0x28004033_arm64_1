package v44;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wm.j f378325d;

    /* renamed from: e */
    public final /* synthetic */ s f378326e;

    public p(wm.j jVar, s sVar) {
        this.f378325d = jVar;
        this.f378326e = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusGreetingAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wm.j jVar = this.f378325d;
        y44.e eVar = (y44.e) jVar.f20435i;
        di5.q qVar = this.f378326e.f378331f;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            Integer numValueOf = Integer.valueOf(jVar.getAdapterPosition());
            kotlin.jvm.internal.o.d(eVar);
            qVar.invoke(view, numValueOf, eVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusGreetingAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
