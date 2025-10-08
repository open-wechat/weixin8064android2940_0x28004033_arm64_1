package fa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga2.b f227608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f227609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f227610f;

    public d(ga2.b bVar, f fVar, int i16) {
        this.f227608d = bVar;
        this.f227609e = fVar;
        this.f227610f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        da2.a aVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetAcceptRecommendItemConvert$bindAcceptButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xd2.p pVar = this.f227608d.f236955f;
        if (pVar != null && (aVar = this.f227609e.f227614e) != null) {
            aVar.e(this.f227610f, pVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetAcceptRecommendItemConvert$bindAcceptButton$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
