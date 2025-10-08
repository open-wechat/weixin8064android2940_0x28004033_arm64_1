package v44;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class q implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm.j f378327d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f378328e;

    public q(wm.j jVar, s sVar) {
        this.f378327d = jVar;
        this.f378328e = sVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusGreetingAdapter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        wm.j jVar = this.f378327d;
        y44.e eVar = (y44.e) jVar.f20435i;
        di5.q qVar = this.f378328e.f378332g;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            Integer numValueOf = Integer.valueOf(jVar.getAdapterPosition());
            kotlin.jvm.internal.o.d(eVar);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusGreetingAdapter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
