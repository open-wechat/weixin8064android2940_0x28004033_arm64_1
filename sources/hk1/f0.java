package hk1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class f0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizPCRecentReadUI f262358d;

    public f0(BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262358d = bizPCRecentReadUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        BizPCRecentReadUI bizPCRecentReadUI = this.f262358d;
        g4Var.d(0, bizPCRecentReadUI.getContext().getResources().getColor(R.color.f35373ac), bizPCRecentReadUI.getString(R.string.alz));
    }
}
