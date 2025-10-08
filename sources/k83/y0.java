package k83;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public final class y0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f287681d;

    public y0(a1 a1Var) {
        this.f287681d = a1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "onClick: " + menuItem.getItemId(), null);
        this.f287681d.f().C3(menuItem.getItemId() == 1);
        com.tencent.mm.plugin.multitalk.model.e3.ga().N(menuItem.getItemId(), true);
    }
}
