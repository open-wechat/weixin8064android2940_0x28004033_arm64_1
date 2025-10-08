package rm1;

import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.ArrayList;
import wq4.br;
import wq4.er;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardHomePageNewUI f346977d;

    /* renamed from: e */
    public final /* synthetic */ er f346978e;

    /* renamed from: f */
    public final /* synthetic */ m f346979f;

    /* renamed from: g */
    public final /* synthetic */ br f346980g;

    /* renamed from: h */
    public final /* synthetic */ int f346981h;

    /* renamed from: i */
    public final /* synthetic */ int f346982i;

    public d(CardHomePageNewUI cardHomePageNewUI, er erVar, m mVar, br brVar, int i16, int i17) {
        this.f346977d = cardHomePageNewUI;
        this.f346978e = erVar;
        this.f346979f = mVar;
        this.f346980g = brVar;
        this.f346981h = i16;
        this.f346982i = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$appendCouponView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CardHomePageNewUI cardHomePageNewUI = this.f346977d;
        cardHomePageNewUI.C = true;
        cardHomePageNewUI.D = 0;
        er erVar = this.f346978e;
        cardHomePageNewUI.K = erVar;
        br brVar = this.f346980g;
        String user_card_id = brVar.f395851d;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        this.f346979f.v(user_card_id);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16324, 1, erVar.f398414d, Integer.valueOf(this.f346981h), brVar.f395851d, 2, Integer.valueOf(this.f346982i), Integer.valueOf(cardHomePageNewUI.F));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$appendCouponView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
