package eb3;

import android.view.MenuItem;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.t4;

/* loaded from: classes4.dex */
public final class l implements t4 {

    /* renamed from: d */
    public final /* synthetic */ n f220110d;

    /* renamed from: e */
    public final /* synthetic */ i1 f220111e;

    public l(n nVar, i1 i1Var) {
        this.f220110d = nVar;
        this.f220111e = i1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            this.f220110d.getActivity().finish();
        } else {
            this.f220111e.t();
        }
    }
}
