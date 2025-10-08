package mu1;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonStoreActionStruct;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.plugin.emoji.ui.v3.banner.EmojiStoreV3BannerLayoutManager;
import com.tencent.mm.plugin.emoji.ui.v3.banner.EmojiStoreV3BannerView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import wq4.rf0;

/* loaded from: classes10.dex */
public final class g extends m {

    /* renamed from: f */
    public final Context f307002f;

    /* renamed from: g */
    public final EmojiStoreV3BannerView f307003g;

    /* renamed from: h */
    public final oh5.g f307004h;

    /* renamed from: i */
    public boolean f307005i;

    /* renamed from: m */
    public final b f307006m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Context context, View itemView, p0 p0Var) {
        super(itemView, p0Var);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f307002f = context;
        View viewFindViewById = itemView.findViewById(R.id.de9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f307003g = (EmojiStoreV3BannerView) viewFindViewById;
        this.f307004h = oh5.h.a(new f(this));
        this.f307005i = true;
        this.f307006m = new b();
    }

    @Override // mu1.m
    public void h(n0 item, List payloads) {
        LinearLayoutManager linearLayoutManager;
        int iY;
        com.tencent.mm.plugin.emoji.model.b bVar;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        this.f307044e = item;
        boolean zIsEmpty = payloads.isEmpty();
        int iW = -1;
        b bVar2 = this.f307006m;
        EmojiStoreV3BannerView emojiStoreV3BannerView = this.f307003g;
        if (zIsEmpty) {
            a aVar = item instanceof a ? (a) item : null;
            if (aVar == null) {
                return;
            }
            List list = aVar.f306970a;
            List list2 = aVar.f306971b;
            Context context = this.f307002f;
            int dimension = (int) context.getResources().getDimension(R.dimen.wd);
            lu1.e eVar = new lu1.e(false, false, false, 0L, 0, 0, 0, 127, null);
            eVar.f300594c = true;
            eVar.f300593b = true;
            eVar.f300597f = dimension;
            eVar.f300592a = true;
            eVar.f300598g = dimension;
            eVar.f300595d = 5000L;
            int dimension2 = (int) context.getResources().getDimension(R.dimen.wf);
            int dimension3 = (int) context.getResources().getDimension(R.dimen.wc);
            this.itemView.setBackgroundResource(R.color.BW_93);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, dimension3);
            layoutParams.setMargins(0, dimension2, 0, 0);
            emojiStoreV3BannerView.setLayoutParams(layoutParams);
            if (this.f307005i) {
                emojiStoreV3BannerView.b(eVar, i());
                emojiStoreV3BannerView.setSizeResolver(bVar2);
            }
            i().x(i().w(list, list2));
            this.f307005i = false;
            i().f300586h = true;
            i().f300585g = aVar.f306972c + 10000;
            emojiStoreV3BannerView.a(bVar2.f307097b);
            return;
        }
        Object obj = payloads.get(payloads.size() - 1);
        if (obj instanceof i) {
            emojiStoreV3BannerView.c();
            return;
        }
        if (obj instanceof j) {
            lu1.f fVar = emojiStoreV3BannerView.f92977h;
            if (fVar != null) {
                fVar.removeCallbacksAndMessages(null);
                return;
            }
            return;
        }
        if (obj instanceof h) {
            lu1.b bVarI = i();
            RecyclerView.LayoutManager currentBannerLayoutManager = emojiStoreV3BannerView.getCurrentBannerLayoutManager();
            int i16 = bVar2.f307097b + 1;
            if (currentBannerLayoutManager == null || !bVarI.f300586h) {
                m2.j(bVarI.f300584f, "reportExpose18662 failed, recyclerview layoutManager null", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (currentBannerLayoutManager instanceof EmojiStoreV3BannerLayoutManager) {
                iW = ((EmojiStoreV3BannerLayoutManager) currentBannerLayoutManager).m();
                for (int i17 = 0; i17 < i16; i17++) {
                    arrayList.add(Integer.valueOf((iW + i17) % bVarI.getItemCount()));
                }
            } else if ((currentBannerLayoutManager instanceof LinearLayoutManager) && (iW = (linearLayoutManager = (LinearLayoutManager) currentBannerLayoutManager).w()) <= (iY = linearLayoutManager.y())) {
                int i18 = iW;
                while (true) {
                    arrayList.add(Integer.valueOf(i18));
                    if (i18 == iY) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder();
            StringBuilder sb7 = new StringBuilder();
            StringBuilder sb8 = new StringBuilder();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                for (int i19 = 0; i19 < size; i19++) {
                    int iIntValue = ((Number) arrayList.get(i19)).intValue();
                    if (iIntValue < bVarI.getItemCount() && iIntValue >= 0 && (bVar = (com.tencent.mm.plugin.emoji.model.b) bVarI.f300583e.get(iIntValue)) != null) {
                        if (iIntValue != iW) {
                            sb6.append("#");
                            sb7.append("#");
                            sb8.append("#");
                        }
                        sb6.append(iIntValue);
                        sb7.append(nu1.a.a(bVar));
                        rf0 rf0Var = bVar.f92146a;
                        sb8.append(rf0Var != null ? rf0Var.f409004e : null);
                    }
                }
                int i26 = bVarI.f300585g;
                String string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String string2 = sb7.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                String string3 = sb8.toString();
                kotlin.jvm.internal.o.f(string3, "toString(...)");
                EmoticonStoreActionStruct emoticonStoreActionStructB = EmojiLogic.b();
                emoticonStoreActionStructB.f53310j = i26;
                emoticonStoreActionStructB.f53306f = 1;
                emoticonStoreActionStructB.f53305e = 1;
                emoticonStoreActionStructB.f53304d = nu1.a.f314726a;
                emoticonStoreActionStructB.p(string);
                emoticonStoreActionStructB.u(string2);
                emoticonStoreActionStructB.q(string3);
                emoticonStoreActionStructB.k();
            }
        }
    }

    public final lu1.b i() {
        return (lu1.b) ((oh5.n) this.f307004h).getValue();
    }
}
