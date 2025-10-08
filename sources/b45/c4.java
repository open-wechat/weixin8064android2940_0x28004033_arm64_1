package b45;

import com.tencent.mm.R;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes.dex */
public class c4 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectConversationUI f12002d;

    public c4(SelectConversationUI selectConversationUI) {
        this.f12002d = selectConversationUI;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SelectConversationUI selectConversationUI = this.f12002d;
        g4Var.f(1, selectConversationUI.getString(R.string.iez));
        g4Var.f(2, selectConversationUI.getString(R.string.f48745if0));
    }
}
