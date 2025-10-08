package rm1;

import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.ArrayList;
import wq4.br;
import wq4.er;

/* loaded from: classes4.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardHomePageNewUI f346985d;

    /* renamed from: e */
    public final /* synthetic */ er f346986e;

    /* renamed from: f */
    public final /* synthetic */ m f346987f;

    /* renamed from: g */
    public final /* synthetic */ br f346988g;

    /* renamed from: h */
    public final /* synthetic */ int f346989h;

    /* renamed from: i */
    public final /* synthetic */ int f346990i;

    public e(CardHomePageNewUI cardHomePageNewUI, er erVar, m mVar, br brVar, int i16, int i17) {
        this.f346985d = cardHomePageNewUI;
        this.f346986e = erVar;
        this.f346987f = mVar;
        this.f346988g = brVar;
        this.f346989h = i16;
        this.f346990i = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$appendCouponView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CardHomePageNewUI cardHomePageNewUI = this.f346985d;
        cardHomePageNewUI.C = true;
        cardHomePageNewUI.D = 0;
        er erVar = this.f346986e;
        cardHomePageNewUI.K = erVar;
        br brVar = this.f346988g;
        String user_card_id = brVar.f395851d;
        kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
        this.f346987f.v(user_card_id);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16324, 1, erVar.f398414d, Integer.valueOf(this.f346989h), brVar.f395851d, 2, Integer.valueOf(this.f346990i), Integer.valueOf(cardHomePageNewUI.F));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$appendCouponView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
