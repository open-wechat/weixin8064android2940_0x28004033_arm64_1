package k82;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ w f287238d;

    /* renamed from: e */
    public final /* synthetic */ xd2.p f287239e;

    public t(w wVar, xd2.p pVar) {
        this.f287238d = wVar;
        this.f287239e = pVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelAnchorListWidget$RecyclerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        w wVar = this.f287238d;
        di5.l lVar = wVar.f287248i;
        if (lVar != null) {
            lVar.invoke(this.f287239e);
        }
        wVar.a();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftPkSelectPanelAnchorListWidget$RecyclerAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
