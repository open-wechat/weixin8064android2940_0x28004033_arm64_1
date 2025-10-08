package hk1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.t4;

/* loaded from: classes3.dex */
public final class j0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizPCRecentReadUI f262368d;

    public j0(BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262368d = bizPCRecentReadUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            BizPCRecentReadUI bizPCRecentReadUI = this.f262368d;
            m2.j(bizPCRecentReadUI.f88626e, "showCloseMakeSureMenu", null);
            i1 i1Var = new i1((Context) bizPCRecentReadUI.getContext(), 1, true);
            i1Var.q(bizPCRecentReadUI.getString(R.string.f46735am0), 17, is4.a.b(bizPCRecentReadUI.getContext(), 12));
            i1Var.f198461i = new f0(bizPCRecentReadUI);
            i1Var.f198469q = new h0(bizPCRecentReadUI);
            i1Var.u();
        }
    }
}
