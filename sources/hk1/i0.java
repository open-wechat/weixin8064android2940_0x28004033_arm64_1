package hk1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class i0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizPCRecentReadUI f262366d;

    public i0(BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262366d = bizPCRecentReadUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.add(0, 0, 1, this.f262366d.getString(R.string.alw));
    }
}
