package wa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.p f390150d;

    /* renamed from: e */
    public final /* synthetic */ w f390151e;

    public k(di5.p pVar, w wVar) {
        this.f390150d = pVar;
        this.f390151e = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f390151e;
        this.f390150d.invoke(Integer.valueOf(wVar.f390191e.f390162i), Integer.valueOf(wVar.f390191e.f390163j));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/widget/FinderLiveNewBattleAnchorTipWidget$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
