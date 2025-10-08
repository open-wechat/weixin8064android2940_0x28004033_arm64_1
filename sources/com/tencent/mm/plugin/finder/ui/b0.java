package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class b0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f121256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f121257e;

    public b0(MMActivity mMActivity, di5.l lVar) {
        this.f121256d = mMActivity;
        this.f121257e = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 3) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.r.f11603a.d(5, new LinkedList(), new LinkedList(), new a0(this.f121256d, this.f121257e));
        }
    }
}
