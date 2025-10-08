package com.tencent.mm.plugin.card.ui.v3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import wq4.qr;

/* loaded from: classes4.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f89921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89922e;

    public d(c75.s0 s0Var, CardHomePageV3UI cardHomePageV3UI) {
        this.f89921d = s0Var;
        this.f89922e = cardHomePageV3UI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$CardConverter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        a aVar = (a) this.f89921d.f20435i;
        int i16 = aVar.a().f400201o;
        CardHomePageV3UI cardHomePageV3UI = this.f89922e;
        if (i16 == 1) {
            um1.d.j((MMActivity) cardHomePageV3UI.getContext(), aVar.a().f400202p, 0);
        } else if (i16 == 2) {
            qr qrVar = aVar.a().f400203q;
            if (qrVar != null) {
                um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
            }
        } else if (i16 != 3) {
            m2.s(cardHomePageV3UI.f89855e, "unknown type " + aVar.a().f400201o, null);
            String user_card_id = aVar.a().f400194e;
            kotlin.jvm.internal.o.f(user_card_id, "user_card_id");
            CardHomePageV3UI.K6(cardHomePageV3UI, user_card_id);
        } else {
            String user_card_id2 = aVar.a().f400194e;
            kotlin.jvm.internal.o.f(user_card_id2, "user_card_id");
            CardHomePageV3UI.K6(cardHomePageV3UI, user_card_id2);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19674, 1, Integer.valueOf(aVar.a().f400199m), aVar.a().f400194e, Long.valueOf(System.currentTimeMillis() / 1000));
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v3/CardHomePageV3UI$CardConverter$onCreateViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
