package qo2;

import android.view.View;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f338388d;

    public h(i iVar) {
        this.f338388d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/teens/FinderTeensGuideBtmDialog$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f338388d;
        iVar.getClass();
        j1.u().d().x(y2.USREINFO_FINDER_TEENS_GUIDE_DONT_REMIND_ME_BOOLEAN_SYNC, Boolean.TRUE);
        a[] aVarArr = a.f338381d;
        iVar.b(3);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/teens/FinderTeensGuideBtmDialog$initView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
