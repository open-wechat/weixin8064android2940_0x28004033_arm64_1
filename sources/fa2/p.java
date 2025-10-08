package fa2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ga2.b f227623d;

    /* renamed from: e */
    public final /* synthetic */ q f227624e;

    /* renamed from: f */
    public final /* synthetic */ int f227625f;

    public p(ga2.b bVar, q qVar, int i16) {
        this.f227623d = bVar;
        this.f227624e = qVar;
        this.f227625f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicWaitItemConvert$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ga2.b bVar = this.f227623d;
        boolean z16 = bVar.f236959m;
        int i16 = this.f227625f;
        q qVar = this.f227624e;
        if (z16) {
            da2.a aVar = qVar.f227626e;
            if (aVar != null) {
                aVar.h(i16, bVar.f236964d);
            }
        } else {
            da2.a aVar2 = qVar.f227626e;
            if (aVar2 != null) {
                aVar2.d(i16, bVar.f236964d);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/convert/FinderLiveMicAnchorItemConvert/FinderLiveMicAnchorWidgetMicWaitItemConvert$onBindViewHolder$4$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
