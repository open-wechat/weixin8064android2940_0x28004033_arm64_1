package wc2;

import android.view.View;
import java.util.ArrayList;
import md2.t4;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f390507d;

    public p(q qVar) {
        this.f390507d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeLicensePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f390507d;
        qVar.getClass();
        uc2.s.f372115a.b(t4.f304215s, qVar.f390511n);
        ((uc2.r) qVar.f390508h).a0(new uc2.a(3, qVar.f390512o, qVar.f390513p, new o(qVar)));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeLicensePanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
