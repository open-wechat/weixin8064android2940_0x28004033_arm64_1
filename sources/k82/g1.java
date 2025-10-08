package k82;

import android.view.View;
import java.util.ArrayList;
import wq4.jo1;
import wq4.no1;

/* loaded from: classes3.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f287162d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f287163e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f287164f;

    public g1(l1 l1Var, h1 h1Var, int i16) {
        this.f287162d = l1Var;
        this.f287163e = h1Var;
        this.f287164f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/gift/widget/KTVGiftBatchSelectPanelWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        l1 l1Var = this.f287162d;
        i82.h hVar = l1Var.f287196b;
        jo1 jo1Var = l1Var.f287203i;
        if (jo1Var == null || (string = jo1Var.getString(0)) == null) {
            string = "";
        }
        i82.h.e(hVar, string, ((no1) this.f287163e.f287167d.get(this.f287164f)).getInteger(0), null, 4, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/gift/widget/KTVGiftBatchSelectPanelWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
