package ko1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import tw4.g4;

/* loaded from: classes.dex */
public final class m implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292220d;

    public m(CleanAllMessagesUI cleanAllMessagesUI) {
        this.f292220d = cleanAllMessagesUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        CleanAllMessagesUI cleanAllMessagesUI = this.f292220d;
        g4Var.f(0, cleanAllMessagesUI.getString(R.string.acb));
        g4Var.x(1, R.string.a_i, cleanAllMessagesUI.getColor(R.color.f36314a31));
    }
}
