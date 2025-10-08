package rm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import tw4.t4;
import wq4.fr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class z implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fr f347110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardHomePageNewUI f347111e;

    public z(fr frVar, CardHomePageNewUI cardHomePageNewUI) {
        this.f347110d = frVar;
        this.f347111e = cardHomePageNewUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            fr frVar = this.f347110d;
            int i17 = frVar.f399315e;
            if (i17 == 1) {
                um1.d.j(this.f347111e, frVar.f399316f, 0);
            } else {
                if (i17 != 2) {
                    return;
                }
                qr qrVar = frVar.f399317g;
                um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
            }
        }
    }
}
