package t35;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.chatroom.ui.RoomAccessVerifyApplicationUI;
import tw4.t4;

/* loaded from: classes7.dex */
public final class e implements t4 {

    /* renamed from: d */
    public final /* synthetic */ f f360665d;

    public e(f fVar) {
        this.f360665d = fVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            nm.i iVar = (nm.i) n0.c(nm.i.class);
            String strV = this.f360665d.f360670e.v();
            ((nm.j) iVar).getClass();
            RoomAccessVerifyApplicationUI.f60897i.a(strV);
        }
    }
}
