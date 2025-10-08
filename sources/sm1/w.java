package sm1;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.card.ui.CardDetailUI;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import wq4.br;
import wq4.qr;

/* loaded from: classes4.dex */
public final class w implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357428a;

    public w(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357428a = couponAndGiftCardListV4UI;
    }

    @Override // me1.n
    public final void a(RecyclerView recyclerView, View view, int i16, long j16) {
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357428a;
        j jVar = couponAndGiftCardListV4UI.f90038q;
        if (jVar == null) {
            kotlin.jvm.internal.o.o("mCardsCardListAdapter");
            throw null;
        }
        a aVarV = jVar.v(i16);
        if (aVarV != null) {
            int i17 = aVarV.f357317a;
            int i18 = i17 != 1 ? i17 != 2 ? -1 : i16 - 1 : i16 - 2;
            br brVar = aVarV.f357319c;
            if (brVar != null) {
                m2.j(couponAndGiftCardListV4UI.f90034m, "go to card detail ui, cardIndex: " + i18 + ", cardID: " + brVar.f395851d + ", cardType: " + brVar.f395866v, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19748, 3, Long.valueOf(System.currentTimeMillis() / ((long) 1000)), brVar.f395851d, Integer.valueOf(i18), 0, 1);
                int i19 = brVar.f395866v;
                if (i19 == 1) {
                    um1.d.j((MMActivity) couponAndGiftCardListV4UI.getContext(), brVar.f395867w, 0);
                } else if (i19 != 2) {
                    Intent intent = new Intent(couponAndGiftCardListV4UI.getContext(), (Class<?>) CardDetailUI.class);
                    intent.putExtra("key_card_id", brVar.f395851d);
                    intent.addFlags(131072);
                    intent.putExtra("key_from_scene", 3);
                    AppCompatActivity context = couponAndGiftCardListV4UI.getContext();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v4/CouponAndGiftCardListV4UI", "gotoCardDetailUI", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v4/CouponAndGiftCardListV4UI", "gotoCardDetailUI", "(I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    qr qrVar = brVar.f395868x;
                    if (qrVar != null) {
                        um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                    }
                }
                couponAndGiftCardListV4UI.f90039r = true;
            }
        }
    }
}
