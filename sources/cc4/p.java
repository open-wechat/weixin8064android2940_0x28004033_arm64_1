package cc4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f22885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f22886e;

    public p(r rVar, q qVar) {
        this.f22885d = rVar;
        this.f22886e = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/thumb/FrameListAdapter$FrameViewHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r rVar = this.f22885d;
        di5.p pVar = rVar.f22895h;
        if (pVar != null) {
            q qVar = this.f22886e;
            Integer numValueOf = Integer.valueOf(qVar.getAdapterPosition());
            Object obj = rVar.f22891d.get(qVar.getAdapterPosition());
            kotlin.jvm.internal.o.f(obj, "get(...)");
            pVar.invoke(numValueOf, obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/thumb/FrameListAdapter$FrameViewHolder$onBind$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
