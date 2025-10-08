package xw4;

import android.content.DialogInterface;
import com.tencent.mm.ui.bizchat.BizChatSelectConversationUI;
import nt0.n8;

/* loaded from: classes7.dex */
public class p0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ cu0.g0 f428115d;

    public p0(BizChatSelectConversationUI bizChatSelectConversationUI, cu0.g0 g0Var) {
        this.f428115d = g0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f428115d);
    }
}
