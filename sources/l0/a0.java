package l0;

import android.content.Context;
import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes12.dex */
public class a0 extends v implements ActionProvider.VisibilityListener {

    /* renamed from: e, reason: collision with root package name */
    public g4.e f294853e;

    public a0(b0 b0Var, Context context, ActionProvider actionProvider) {
        super(b0Var, context, actionProvider);
    }

    @Override // g4.f
    public boolean a() {
        return this.f294989c.isVisible();
    }

    @Override // g4.f
    public View b(MenuItem menuItem) {
        return this.f294989c.onCreateActionView(menuItem);
    }

    @Override // g4.f
    public boolean c() {
        return this.f294989c.overridesItemVisibility();
    }

    @Override // g4.f
    public void d(g4.e eVar) {
        this.f294853e = eVar;
        this.f294989c.setVisibilityListener(eVar != null ? this : null);
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public void onActionProviderVisibilityChanged(boolean z16) {
        g4.e eVar = this.f294853e;
        if (eVar != null) {
            r rVar = ((t) eVar).f294968a.f294982t;
            rVar.f294952n = true;
            rVar.p(true);
        }
    }
}
