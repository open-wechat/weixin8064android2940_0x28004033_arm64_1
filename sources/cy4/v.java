package cy4;

import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;
import com.tencent.mm.pluginsdk.ui.chat.ChattingScrollLayout;
import com.tencent.mm.ui.chatting.component.n8;
import hx4.k0;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f206900d;

    public v(y yVar) {
        this.f206900d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ChattingScrollLayout chattingScrollLayout;
        k0 k0Var;
        y yVar = this.f206900d;
        ChatFooter chatFooter = null;
        y.f4(yVar, yVar.getActivity().getWindow(), null, 2, null);
        u uVar = new u(yVar);
        yVar.getClass();
        nx4.c cVar = yVar.L3().f186525f;
        if (cVar != null && (k0Var = (k0) cVar.f315255c.a(k0.class)) != null) {
            chatFooter = ((n8) k0Var).f187816e;
        }
        if (chatFooter == null || (chattingScrollLayout = chatFooter.Q1) == null) {
            return;
        }
        LinkedList linkedList = (LinkedList) chattingScrollLayout.f179824s;
        if (linkedList.contains(uVar)) {
            return;
        }
        linkedList.add(uVar);
    }
}
