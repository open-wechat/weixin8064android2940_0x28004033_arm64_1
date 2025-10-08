package j43;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendHistoryUI;
import tw4.t4;

/* loaded from: classes4.dex */
public class s0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f276758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MassSendHistoryUI f276759e;

    public s0(MassSendHistoryUI massSendHistoryUI, int i16) {
        this.f276759e = massSendHistoryUI;
        this.f276758d = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            MassSendHistoryUI massSendHistoryUI = this.f276759e;
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) massSendHistoryUI.getContext(), 1, true);
            i1Var.f198461i = new q0(this);
            i1Var.f198469q = new r0(this);
            i1Var.q(massSendHistoryUI.getResources().getString(R.string.m68), 17, 0);
            i1Var.u();
        }
    }
}
