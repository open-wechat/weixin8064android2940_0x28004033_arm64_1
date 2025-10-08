package ji4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f280261d;

    public e(i iVar) {
        this.f280261d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/teach/global/FTSGlobalTeachController$onInitRecyclerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f280261d;
        iVar.f().d().a();
        iVar.f().f();
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/teach/global/FTSGlobalTeachController$onInitRecyclerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
