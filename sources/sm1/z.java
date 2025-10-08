package sm1;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.card.ui.v4.CouponAndGiftCardListV4UI;

/* loaded from: classes4.dex */
public final class z implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CouponAndGiftCardListV4UI f357434d;

    public z(CouponAndGiftCardListV4UI couponAndGiftCardListV4UI) {
        this.f357434d = couponAndGiftCardListV4UI;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        contextMenu.add(0, 1, 0, this.f357434d.getString(R.string.f46338t0));
    }
}
