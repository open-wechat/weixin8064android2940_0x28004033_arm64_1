package od2;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class h8 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k8 f318239d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f318240e;

    public h8(k8 k8Var, i8 i8Var) {
        this.f318239d = k8Var;
        this.f318240e = i8Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        di5.l lVar;
        if (i16 != 0 || (lVar = this.f318239d.f318341g) == null) {
            return;
        }
        lVar.invoke(this.f318240e.f318274f);
    }
}
