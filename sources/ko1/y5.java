package ko1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import tw4.g4;

/* loaded from: classes.dex */
public final class y5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f292561d;

    public y5(CleanOtherAccountUI cleanOtherAccountUI) {
        this.f292561d = cleanOtherAccountUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.x(0, R.string.e1s, this.f292561d.getColor(R.color.f36314a31));
    }
}
