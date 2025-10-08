package ko1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import tw4.g4;

/* loaded from: classes.dex */
public final class e6 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f291974d;

    public e6(CleanOtherAccountUI cleanOtherAccountUI) {
        this.f291974d = cleanOtherAccountUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.x(0, R.string.b8d, this.f291974d.getColor(R.color.f36314a31));
    }
}
