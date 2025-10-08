package v44;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wm.j f378300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f378301e;

    public e(wm.j jVar, h hVar) {
        this.f378300d = jVar;
        this.f378301e = hVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusConversationAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wm.j jVar = this.f378300d;
        y44.a aVar = (y44.a) jVar.f20435i;
        di5.q qVar = this.f378301e.f378308g;
        if (qVar != null) {
            kotlin.jvm.internal.o.d(view);
            Integer numValueOf = Integer.valueOf(jVar.getAdapterPosition());
            kotlin.jvm.internal.o.d(aVar);
            qVar.invoke(view, numValueOf, aVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/conversation/adapter/TextStatusConversationAdapter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
