package qe;

import android.content.Context;
import android.view.MenuItem;
import rd5.t0;
import tw4.t4;

/* loaded from: classes6.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f335819d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f335820e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f335821f;

    public i(String str, Context context, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f335819d = str;
        this.f335820e = context;
        this.f335821f = bVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            q.f335827a.b(this.f335819d, 0);
            ((t0) t0.f344539d).B(new g(this.f335820e, this.f335821f));
            return;
        }
        if (itemId == 1) {
            q.f335827a.b(this.f335819d, 1);
            ((t0) t0.f344539d).B(new e(this.f335820e, this.f335821f));
            return;
        }
        if (itemId != 2) {
            q.f335827a.b(this.f335819d, 0);
            ((t0) t0.f344539d).B(new h(this.f335820e, this.f335821f));
            return;
        }
        q.f335827a.b(this.f335819d, 2);
        ((t0) t0.f344539d).B(new f(this.f335820e, this.f335821f));
    }
}
