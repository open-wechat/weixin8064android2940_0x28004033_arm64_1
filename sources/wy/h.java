package wy;

import android.view.MenuItem;
import org.json.JSONException;
import ox.y1;
import tw4.t4;
import zx.v;

/* loaded from: classes.dex */
public final class h implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f418094d;

    public h(a aVar) {
        this.f418094d = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        if (menuItem != null) {
            int itemId = menuItem.getItemId();
            v vVar = (v) this.f418094d;
            vVar.a(itemId, null);
            y1 y1Var = vVar.f447867b;
            if (y1Var != null) {
                y1Var.c(null);
            }
        }
    }
}
