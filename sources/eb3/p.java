package eb3;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f220130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xa3.b f220131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f220132f;

    public p(w wVar, xa3.b bVar, q qVar) {
        this.f220130d = wVar;
        this.f220131e = bVar;
        this.f220132f = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectsAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f220130d;
        wVar.x(false);
        xa3.b bVar = this.f220131e;
        wVar.f220143r = bVar != null ? bVar.f421871a : null;
        q qVar = this.f220132f;
        qVar.notifyItemRangeChanged(0, qVar.getItemCount());
        wVar.f220141p.invoke(bVar, Boolean.FALSE);
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/free/MusicMvFlexTransitionEditDialog$EffectsAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
