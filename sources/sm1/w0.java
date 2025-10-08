package sm1;

import com.tencent.mm.plugin.card.ui.v4.HistoryCardListUI;
import wq4.fr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class w0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HistoryCardListUI f357429d;

    public w0(HistoryCardListUI historyCardListUI) {
        this.f357429d = historyCardListUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        qr qrVar;
        fr frVar = (fr) obj;
        int i16 = HistoryCardListUI.f90041s;
        HistoryCardListUI historyCardListUI = this.f357429d;
        historyCardListUI.getClass();
        if (frVar != null) {
            int i17 = frVar.f399315e;
            if (i17 != 1) {
                if (i17 == 2 && (qrVar = frVar.f399317g) != null) {
                    um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
                    return;
                }
                return;
            }
            String str = frVar.f399316f;
            if (str != null) {
                um1.d.j(historyCardListUI, str, 0);
            }
        }
    }
}
