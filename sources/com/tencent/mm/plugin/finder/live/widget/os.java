package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.ur1;

/* loaded from: classes.dex */
public final class os implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zs f112754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ur1 f112755e;

    public os(zs zsVar, ur1 ur1Var) {
        this.f112754d = zsVar;
        this.f112755e = ur1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1000) {
            zs zsVar = this.f112754d;
            zs.S(zsVar).a();
            ur1 ur1Var = this.f112755e;
            if (ur1Var.getInteger(7) == 1) {
                Context context = zsVar.f111497e;
                tw4.u7.g(context, context.getString(R.string.lij));
            } else {
                kotlinx.coroutines.x0 x0Var = zsVar.E;
                if (x0Var != null) {
                    kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new ns(zsVar, ur1Var, null), 2, null);
                }
            }
        }
    }
}
