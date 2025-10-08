package t35;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;
import v52.u0;

/* loaded from: classes7.dex */
public final class k implements t4 {

    /* renamed from: d */
    public final /* synthetic */ l f360689d;

    /* renamed from: e */
    public final /* synthetic */ long f360690e;

    public k(l lVar, long j16) {
        this.f360689d = lVar;
        this.f360690e = j16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            String str = this.f360689d.f360693g;
            long j16 = this.f360690e;
            m2.j(str, "click close finder live tipsbar, liveId:".concat(ah0.v.t(j16)), null);
            dd2.v vVarAa = ((u0) ((zb5.c0) n0.c(zb5.c0.class))).aa();
            if (vVarAa != null) {
                vVarAa.G0(j16, true);
            }
        }
    }
}
