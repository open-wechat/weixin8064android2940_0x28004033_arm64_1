package hk1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.ui.widget.dialog.i1;

/* loaded from: classes3.dex */
public final class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizPCRecentReadUI f262350d;

    public d0(BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262350d = bizPCRecentReadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = BizPCRecentReadUI.f88625i;
        BizPCRecentReadUI bizPCRecentReadUI = this.f262350d;
        bizPCRecentReadUI.getClass();
        i1 i1Var = new i1((Context) bizPCRecentReadUI.getContext(), 1, false);
        i1Var.f198461i = new i0(bizPCRecentReadUI);
        i1Var.f198469q = new j0(bizPCRecentReadUI);
        i1Var.u();
        return true;
    }
}
