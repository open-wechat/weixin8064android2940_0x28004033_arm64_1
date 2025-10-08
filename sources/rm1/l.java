package rm1;

import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.er;
import wq4.qr;

/* loaded from: classes4.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ er f347024d;

    /* renamed from: e */
    public final /* synthetic */ CardHomePageNewUI f347025e;

    /* renamed from: f */
    public final /* synthetic */ m f347026f;

    /* renamed from: g */
    public final /* synthetic */ int f347027g;

    public l(er erVar, CardHomePageNewUI cardHomePageNewUI, m mVar, int i16) {
        this.f347024d = erVar;
        this.f347025e = cardHomePageNewUI;
        this.f347026f = mVar;
        this.f347027g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$showMiniAppLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        er erVar = this.f347024d;
        qr qrVar = erVar.f398426s;
        CardHomePageNewUI cardHomePageNewUI = this.f347025e;
        if (qrVar != null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(qrVar != null);
            m2.j("MicroMsg.CardHomePageNewUI", "detail goto mini app %s", objArr);
            cardHomePageNewUI.C = true;
            cardHomePageNewUI.D = 0;
            cardHomePageNewUI.K = erVar;
            qr qrVar2 = erVar.f398426s;
            um1.d.f(qrVar2.f408458d, qrVar2.f408459e, qrVar2.f408460f);
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        a aVar = this.f347026f.f347049x;
        kotlin.jvm.internal.o.d(aVar);
        er erVar2 = aVar.f346961a;
        kotlin.jvm.internal.o.d(erVar2);
        g0Var.c(16324, 1, erVar2.f398414d, 0, 0, 6, Integer.valueOf(this.f347027g), Integer.valueOf(cardHomePageNewUI.F));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$HomePageVH$showMiniAppLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
