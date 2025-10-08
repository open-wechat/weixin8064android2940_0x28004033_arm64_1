package qw4;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes8.dex */
public class n implements t4 {

    /* renamed from: d */
    public final /* synthetic */ z f340758d;

    public n(z zVar) {
        this.f340758d = zVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        y yVar = this.f340758d.f340774c;
        if (yVar == null) {
            m2.e("MicroMsg.AppBrandServiceActionSheet", "resetOnCreateMenuListener, state is null", null);
        } else {
            yVar.onMMMenuItemSelected(menuItem, i16);
        }
    }
}
