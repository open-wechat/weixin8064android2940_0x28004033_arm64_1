package lb2;

import android.view.MenuItem;
import tw4.t4;
import xd2.z;

/* loaded from: classes.dex */
public final class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f297358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f297359e;

    public h(k kVar, di5.l lVar) {
        this.f297358d = kVar;
        this.f297359e = lVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        z zVar;
        int itemId = menuItem.getItemId();
        di5.l lVar = this.f297359e;
        k kVar = this.f297358d;
        if (itemId != 1) {
            if (itemId == 2 && (zVar = kVar.f297367h) != null) {
                lVar.invoke(new a(zVar));
                return;
            }
            return;
        }
        z zVar2 = kVar.f297367h;
        if (zVar2 != null) {
            lVar.invoke(new b(zVar2));
        }
    }
}
