package xw4;

import android.content.DialogInterface;
import com.tencent.mm.ui.bizchat.BizChatSelectConversationUI;

/* loaded from: classes7.dex */
public class q0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ BizChatSelectConversationUI f428117d;

    public q0(BizChatSelectConversationUI bizChatSelectConversationUI) {
        this.f428117d = bizChatSelectConversationUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f428117d.finish();
    }
}
