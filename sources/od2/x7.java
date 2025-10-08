package od2;

import android.view.MenuItem;
import java.util.ArrayList;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class x7 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y7 f318696d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f318697e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f318698f;

    public x7(y7 y7Var, int i16, sq1 sq1Var) {
        this.f318696d = y7Var;
        this.f318697e = i16;
        this.f318698f = sq1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            y7 y7Var = this.f318696d;
            y7Var.getClass();
            StringBuilder sb6 = new StringBuilder("Delete song position ");
            int i17 = this.f318697e;
            sb6.append(i17);
            sb6.append(", ");
            sq1 sq1Var = this.f318698f;
            sb6.append(sq1Var.f410093e);
            sb6.append(", name ");
            sb6.append(sq1Var.f410100o.f412736d.f411871e);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRequestSongPlayListAdapter", sb6.toString(), null);
            ArrayList arrayList = (ArrayList) y7Var.f318736p;
            arrayList.remove(i17);
            y7Var.notifyItemRemoved(i17);
            y7Var.notifyItemRangeChanged(i17, arrayList.size() - i17);
            kotlinx.coroutines.x0 x0Var = y7Var.f318735o;
            if (x0Var != null) {
                kotlinx.coroutines.l.d(x0Var, null, null, new v7(y7Var, sq1Var, null), 3, null);
            }
        }
    }
}
