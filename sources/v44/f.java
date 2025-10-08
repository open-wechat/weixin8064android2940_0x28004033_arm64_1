package v44;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class f implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm.j f378302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f378303e;

    public f(wm.j jVar, h hVar) {
        this.f378302d = jVar;
        this.f378303e = hVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusConversationAdapter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        wm.j jVar = this.f378302d;
        y44.a aVar = (y44.a) jVar.f20435i;
        di5.q qVar = this.f378303e.f378309h;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            Integer numValueOf = Integer.valueOf(jVar.getAdapterPosition());
            kotlin.jvm.internal.o.d(aVar);
            qVar.invoke(view, numValueOf, aVar);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusConversationAdapter$onCreateViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
