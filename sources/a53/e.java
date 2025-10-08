package a53;

import android.view.MenuItem;
import qo4.w1;
import tw4.h4;
import tw4.t4;

/* loaded from: classes3.dex */
public final class e implements t4 {

    /* renamed from: d */
    public final /* synthetic */ w1 f1231d;

    /* renamed from: e */
    public final /* synthetic */ k f1232e;

    public e(w1 w1Var, k kVar) {
        this.f1231d = w1Var;
        this.f1232e = kVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        h4 h4Var = menuItem instanceof h4 ? (h4) menuItem : null;
        if (h4Var != null) {
            ((com.tencent.mm.pluginsdk.forward.m) this.f1231d).Fa(h4Var, new d(this.f1232e));
        }
    }
}
