package rm1;

import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.ArrayList;
import wq4.er;

/* loaded from: classes4.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f347017d;

    /* renamed from: e */
    public final /* synthetic */ int f347018e;

    /* renamed from: f */
    public final /* synthetic */ er f347019f;

    /* renamed from: g */
    public final /* synthetic */ CardHomePageNewUI f347020g;

    public k(m mVar, int i16, er erVar, CardHomePageNewUI cardHomePageNewUI) {
        this.f347017d = mVar;
        this.f347018e = i16;
        this.f347019f = erVar;
        this.f347020g = cardHomePageNewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$showExpandLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f347017d;
        a aVar = mVar.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        int childCount = mVar.j().getChildCount();
        kotlin.jvm.internal.o.d(erVar);
        int i16 = erVar.f398429v;
        int i17 = this.f347018e;
        if (childCount < i16) {
            mVar.i(erVar.f398430w, -1, i17);
            if (erVar.f398430w >= erVar.f398429v) {
                mVar.n().setVisibility(8);
            } else {
                mVar.C(true, i17);
            }
        }
        a aVar2 = mVar.f347049x;
        if (aVar2 != null) {
            aVar2.f346965e = true;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        er erVar2 = this.f347019f;
        kotlin.jvm.internal.o.d(erVar2);
        g0Var.c(16324, 1, erVar2.f398414d, 0, 0, 4, Integer.valueOf(i17), Integer.valueOf(this.f347020g.F));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$showExpandLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
