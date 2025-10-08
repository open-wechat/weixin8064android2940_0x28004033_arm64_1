package sm1;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;
import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.fr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class r implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357419d;

    public r(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357419d = couponAndGiftCardListV4UI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        fr frVar = (fr) obj;
        int i16 = CouponAndGiftCardListV4UI.f90033t;
        CouponAndGiftCardListV4UI couponAndGiftCardListV4UI = this.f357419d;
        couponAndGiftCardListV4UI.getClass();
        if (frVar != null) {
            int i17 = frVar.f399315e;
            if (i17 == 1) {
                String str2 = frVar.f399316f;
                if (str2 != null) {
                    um1.d.j(couponAndGiftCardListV4UI, str2, 0);
                    return;
                }
                return;
            }
            if (i17 == 2) {
                qr qrVar = frVar.f399317g;
                if (qrVar != null) {
                    um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                    return;
                }
                return;
            }
            if (i17 == 3 && (str = frVar.f399318h) != null && kotlin.jvm.internal.o.b(str, "weixin://mktcard/couponv2history")) {
                String str3 = frVar.f399314d;
                m2.j(couponAndGiftCardListV4UI.f90034m, "go to coupon history card list: title " + str3, null);
                Intent intent = new Intent(couponAndGiftCardListV4UI.getContext(), (Class<?>) HistoryCardListUI.class);
                intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, str3);
                intent.putExtra("card_type", 2);
                AppCompatActivity context = couponAndGiftCardListV4UI.getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/v4/CouponAndGiftCardListV4UI", "gotoCouponHistoryCardListUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/card/ui/v4/CouponAndGiftCardListV4UI", "gotoCouponHistoryCardListUI", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 3, 2);
            }
        }
    }
}
