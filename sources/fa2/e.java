package fa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga2.b f227611d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f227612e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f227613f;

    public e(ga2.b bVar, f fVar, int i16) {
        this.f227611d = bVar;
        this.f227612e = fVar;
        this.f227613f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetAcceptRecommendItemConvert$bindApplyButton$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ga2.b bVar = this.f227611d;
        boolean z16 = bVar.f236959m;
        int i16 = this.f227613f;
        f fVar = this.f227612e;
        if (z16) {
            da2.a aVar = fVar.f227614e;
            if (aVar != null) {
                aVar.h(i16, bVar.f236964d);
            }
        } else {
            da2.a aVar2 = fVar.f227614e;
            if (aVar2 != null) {
                aVar2.d(i16, bVar.f236964d);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetAcceptRecommendItemConvert$bindApplyButton$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
