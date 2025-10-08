package wm2;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import tw4.t4;
import vi2.g1;

/* loaded from: classes2.dex */
public final class k implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f393616d;

    public k(n nVar) {
        this.f393616d = nVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        n nVar = this.f393616d;
        if (itemId != 4) {
            if (itemId != 5) {
                return;
            }
            io2.p pVar = nVar.f393629g;
            pVar.f271731e.invoke(Boolean.TRUE);
            pVar.f271736m = true;
            pVar.f271733g.setVisibility(0);
            return;
        }
        MMActivity activity = nVar.f393626d;
        kotlin.jvm.internal.o.g(activity, "activity");
        a aVar = ((g1) d05.z.f207384a.a(activity).a(g1.class)).f382253f;
        if (aVar != null) {
            aVar.f393570g.d();
        }
    }
}
