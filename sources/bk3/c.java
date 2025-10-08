package bk3;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f16825d;

    /* renamed from: e */
    public final /* synthetic */ s0 f16826e;

    /* renamed from: f */
    public final /* synthetic */ g f16827f;

    public c(d dVar, s0 s0Var, g gVar) {
        this.f16825d = dVar;
        this.f16826e = s0Var;
        this.f16827f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/music/model/AbsMusicPickerListItemConvert$setUseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pj3.b bVar = this.f16825d.f16829f;
        if (bVar != null) {
            s0 s0Var = this.f16826e;
            View itemView = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            bVar.s(itemView, this.f16827f, s0Var.getAdapterPosition());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/music/model/AbsMusicPickerListItemConvert$setUseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
