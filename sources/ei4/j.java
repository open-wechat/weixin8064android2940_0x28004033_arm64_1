package ei4;

import android.view.View;
import ci4.p;
import java.util.ArrayList;
import ji4.o0;

/* loaded from: classes9.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f221712d;

    public j(l lVar) {
        this.f221712d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f221712d;
        ki4.h hVar = (ki4.h) lVar.f221715b;
        hVar.f290392i = true;
        hVar.h(true);
        hVar.f290384a.f229610b.c(hVar.e(hi4.d.f262006n, "\u5220\u9664"));
        di4.j jVar = lVar.f221714a;
        ((o0) jVar).g();
        ci4.i iVar = ((o0) jVar).f280298c;
        if (iVar != null) {
            ((ci4.e) ((p) iVar).f23941e).f23915a.h();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
