package di4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fi4.b f211753d;

    public g(fi4.b bVar) {
        this.f211753d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachAISearchViewItem$bindData$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ki4.b bVar = (ki4.b) this.f211753d;
        bVar.f290349b.f229610b.c(bVar.a(hi4.d.f262004i));
        ci4.i iVar = bVar.f290349b.f290471c;
        if (iVar != null) {
            ((ci4.e) ((ci4.p) iVar).f23941e).f23915a.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/box/FTSTeachAISearchViewItem$bindData$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
