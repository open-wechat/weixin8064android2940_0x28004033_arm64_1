package ed2;

import android.view.View;
import java.util.ArrayList;
import wq4.s12;

/* loaded from: classes7.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f220500d;

    /* renamed from: e */
    public final /* synthetic */ l44.a f220501e;

    /* renamed from: f */
    public final /* synthetic */ s12 f220502f;

    public b(c cVar, l44.a aVar, s12 s12Var) {
        this.f220500d = cVar;
        this.f220501e = aVar;
        this.f220502f = s12Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/teenmode/FinderLiveAuthorizationFiller$fillCellByWard$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c.l(this.f220500d, this.f220501e, this.f220502f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/teenmode/FinderLiveAuthorizationFiller$fillCellByWard$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
