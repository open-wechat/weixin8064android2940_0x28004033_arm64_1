package pl3;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes.dex */
public final class b0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f328161d;

    public b0(d0 d0Var) {
        this.f328161d = d0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            ah0.v.N("SharedBlockDetectList", new a0(this.f328161d));
        }
    }
}
