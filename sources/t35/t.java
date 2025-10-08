package t35;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import tw4.t4;

/* loaded from: classes7.dex */
public final class t implements t4 {

    /* renamed from: d */
    public final /* synthetic */ u f360713d;

    /* renamed from: e */
    public final /* synthetic */ u35.h f360714e;

    public t(u uVar, u35.h hVar) {
        this.f360713d = uVar;
        this.f360714e = hVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Integer numValueOf = menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            g0.INSTANCE.c(27193, 1, 3);
            mq4.r rVar = (mq4.r) n0.c(mq4.r.class);
            String strV = this.f360713d.f360715e.v();
            u35.h hVar = this.f360714e;
            ((d73.g) rVar).ga(strV, hVar.f369721u);
            hVar.f369713e = 3;
        }
    }
}
