package androidx.appcompat.widget;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class t implements l0.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ActionMenuView f5560d;

    public t(ActionMenuView actionMenuView) {
        this.f5560d = actionMenuView;
    }

    @Override // l0.p
    public boolean b(l0.r rVar, MenuItem menuItem) {
        u uVar = this.f5560d.G;
        if (uVar == null) {
            return false;
        }
        v2 v2Var = ((r2) uVar).f5555a.M;
        return v2Var != null ? ((k0.m) ((androidx.appcompat.app.m0) v2Var).f5049a.f5059c).onMenuItemSelected(0, menuItem) : false;
    }

    @Override // l0.p
    public void c(l0.r rVar) {
        l0.p pVar = this.f5560d.B;
        if (pVar != null) {
            pVar.c(rVar);
        }
    }
}
