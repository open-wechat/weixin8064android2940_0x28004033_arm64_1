package ed2;

import android.view.View;
import java.util.ArrayList;
import wq4.s12;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f220497d;

    /* renamed from: e */
    public final /* synthetic */ l44.a f220498e;

    /* renamed from: f */
    public final /* synthetic */ s12 f220499f;

    public a(c cVar, l44.a aVar, s12 s12Var) {
        this.f220497d = cVar;
        this.f220498e = aVar;
        this.f220499f = s12Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/teenmode/FinderLiveAuthorizationFiller$fillCellByGuard$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c.l(this.f220497d, this.f220498e, this.f220499f);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/teenmode/FinderLiveAuthorizationFiller$fillCellByGuard$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
