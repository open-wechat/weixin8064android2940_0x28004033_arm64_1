package rm1;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.er;
import wq4.qr;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardHomePageNewUI f346994d;

    /* renamed from: e */
    public final /* synthetic */ er f346995e;

    /* renamed from: f */
    public final /* synthetic */ er f346996f;

    /* renamed from: g */
    public final /* synthetic */ m f346997g;

    /* renamed from: h */
    public final /* synthetic */ int f346998h;

    public f(CardHomePageNewUI cardHomePageNewUI, er erVar, er erVar2, m mVar, int i16) {
        this.f346994d = cardHomePageNewUI;
        this.f346995e = erVar;
        this.f346996f = erVar2;
        this.f346997g = mVar;
        this.f346998h = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$setModel$1$headerClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.CardHomePageNewUI", "click header", null);
        CardHomePageNewUI cardHomePageNewUI = this.f346994d;
        cardHomePageNewUI.C = true;
        cardHomePageNewUI.D = 0;
        cardHomePageNewUI.K = this.f346995e;
        er erVar = this.f346996f;
        int i16 = erVar.f398419i;
        if (i16 == 1) {
            Context context = this.f346997g.itemView.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            um1.d.j((MMActivity) context, erVar.f398420m, 0);
        } else if (i16 == 2) {
            qr qrVar = erVar.f398421n;
            um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16324, 1, erVar.f398414d, 0, 0, 1, Integer.valueOf(this.f346998h), Integer.valueOf(cardHomePageNewUI.F));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$setModel$1$headerClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
