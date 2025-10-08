package k82;

import android.view.View;
import java.util.ArrayList;
import wq4.no1;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f287190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f287191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f287192f;

    public l(q qVar, m mVar, int i16) {
        this.f287190d = qVar;
        this.f287191e = mVar;
        this.f287192f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/GiftBatchSelectPanelWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f287190d;
        i82.h hVar = qVar.f287225c;
        z52.h hVar2 = qVar.f287230h;
        String str = hVar2 != null ? hVar2.field_rewardProductId : null;
        if (str == null) {
            str = "";
        }
        i82.h.e(hVar, str, ((no1) this.f287191e.f287205d.get(this.f287192f)).getInteger(0), null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/GiftBatchSelectPanelWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
