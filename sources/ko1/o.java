package ko1;

import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import tw4.g4;

/* loaded from: classes.dex */
public final class o implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292326d;

    public o(CleanAllMessagesUI cleanAllMessagesUI) {
        this.f292326d = cleanAllMessagesUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        g4Var.x(0, R.string.a_i, this.f292326d.getColor(R.color.f36314a31));
    }
}
