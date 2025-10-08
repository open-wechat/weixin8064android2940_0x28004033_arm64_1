package rm1;

import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.ArrayList;
import wq4.er;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f347011d;

    /* renamed from: e */
    public final /* synthetic */ int f347012e;

    /* renamed from: f */
    public final /* synthetic */ er f347013f;

    /* renamed from: g */
    public final /* synthetic */ CardHomePageNewUI f347014g;

    public j(m mVar, int i16, er erVar, CardHomePageNewUI cardHomePageNewUI) {
        this.f347011d = mVar;
        this.f347012e = i16;
        this.f347013f = erVar;
        this.f347014g = cardHomePageNewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$showCollapseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f347011d;
        a aVar = mVar.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar = aVar.f346961a;
        int childCount = mVar.j().getChildCount();
        kotlin.jvm.internal.o.d(erVar);
        if (childCount > erVar.f398430w) {
            mVar.j().getChildCount();
            int childCount2 = mVar.j().getChildCount() - 1;
            int i16 = erVar.f398430w;
            if (i16 <= childCount2) {
                while (true) {
                    mVar.j().removeViewAt(childCount2);
                    if (childCount2 == i16) {
                        break;
                    } else {
                        childCount2--;
                    }
                }
            }
        }
        int i17 = this.f347012e;
        mVar.C(false, i17);
        a aVar2 = mVar.f347049x;
        if (aVar2 != null) {
            aVar2.f346965e = false;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        er erVar2 = this.f347013f;
        kotlin.jvm.internal.o.d(erVar2);
        g0Var.c(16324, 1, erVar2.f398414d, 0, 0, 5, Integer.valueOf(i17), Integer.valueOf(this.f347014g.F));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$showCollapseLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
