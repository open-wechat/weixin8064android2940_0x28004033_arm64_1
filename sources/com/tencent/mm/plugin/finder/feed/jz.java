package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import gf5.vc0;
import wq4.e54;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class jz extends j1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public jz(MMActivity context, int i16, int i17, boolean z16, int i18, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        boolean z18 = (i19 & 8) != 0 ? false : z16;
        int i26 = (i19 & 16) != 0 ? -1 : i18;
        boolean z19 = (i19 & 32) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z18, i26, z19);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) {
        ss0 ss0Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        int iX = i16 - ((c75.n0) adapter).X();
        if (iX < 0 || iX >= u().f103191e.getSize()) {
            return;
        }
        Object obj = u().f103191e.getDataListJustForAdapter().get(iX);
        nj2.b bVar = obj instanceof nj2.b ? (nj2.b) obj : null;
        StringBuilder sb6 = new StringBuilder("onClick ");
        sb6.append(iX);
        sb6.append(" id:");
        sb6.append((bVar == null || (ss0Var = bVar.f311858d) == null) ? null : ss0Var.getString(14));
        sb6.append(", pos:");
        sb6.append(iX);
        com.tencent.mm.sdk.platformtools.m2.j("TingAudioCollectionViewCallback", sb6.toString(), null);
        if (bVar != null) {
            e54 e54Var = new e54();
            e54Var.f397934d = bVar.f311858d.getString(14);
            e54Var.f397941n = 9;
            e54Var.K = true;
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.plugin.finder.assist.j0.eh((com.tencent.mm.plugin.finder.assist.j0) mVarC, this.f101159d, nj2.a.a(e54Var), vc0.TingScene_FinderProfileAudio, false, this.f101163h, 8, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        return new iz();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return new GridLayoutManager(context, 2);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
