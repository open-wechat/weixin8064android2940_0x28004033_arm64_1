package ei4;

import android.view.View;
import java.util.ArrayList;
import ji4.o0;

/* loaded from: classes9.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f221705d;

    public c(l lVar) {
        this.f221705d = lVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l lVar = this.f221705d;
        ki4.h hVar = (ki4.h) lVar.f221715b;
        hVar.f290392i = false;
        hVar.h(false);
        hVar.f290384a.f229610b.c(hVar.e(hi4.d.f262006n, "\u5220\u9664"));
        ((o0) lVar.f221714a).g();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/base/item/FTSTeachHistoryTitleItem$bindData$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
