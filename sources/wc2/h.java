package wc2;

import android.view.View;
import java.util.ArrayList;
import md2.t4;
import org.json.JSONException;
import zd2.m5;
import zd2.q5;

/* loaded from: classes.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f390486d;

    public h(n nVar) {
        this.f390486d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeDialogWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f390486d;
        uc2.r rVar = (uc2.r) nVar.f390495h;
        rVar.getClass();
        ((q5) rVar.P0(q5.class)).f444026n.postValue(m5.f443943a);
        nVar.a();
        uc2.s.f372115a.a(t4.f304205f, nVar.f390501q);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeDialogWidget$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
