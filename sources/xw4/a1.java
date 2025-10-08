package xw4;

import android.content.DialogInterface;
import android.content.Intent;
import bu0.x2;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;
import com.tencent.mm.ui.widget.dialog.r3;
import rg0.j1;
import tw4.e1;

/* loaded from: classes7.dex */
public class a1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizChatroomInfoUI f428014d;

    public a1(BizChatroomInfoUI bizChatroomInfoUI) {
        this.f428014d = bizChatroomInfoUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = BizChatroomInfoUI.I;
        BizChatroomInfoUI bizChatroomInfoUI = this.f428014d;
        bizChatroomInfoUI.getClass();
        m2.j("MicroMsg.BizChatroomInfoUI", "deleteChatroom", null);
        cu0.y yVarMa = x2.ma();
        String str = bizChatroomInfoUI.f186353p;
        String str2 = bizChatroomInfoUI.f186363z.field_bizChatServId;
        yVarMa.getClass();
        j1.n().f345592b.g(new cu0.n0(str, str2));
        bizChatroomInfoUI.G = false;
        r3 r3VarP = e1.P(bizChatroomInfoUI, bizChatroomInfoUI.getString(R.string.yv), bizChatroomInfoUI.getString(R.string.zq), true, true, new b1(bizChatroomInfoUI));
        j1.e().j(new nt0.f0(bizChatroomInfoUI.f186353p, bizChatroomInfoUI.f186354q, new r0(bizChatroomInfoUI, r3VarP)));
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("Contact_User", bizChatroomInfoUI.f186353p);
        oq4.l.j(bizChatroomInfoUI.getContext(), "brandservice", ".ui.BizChatConversationUI", intent, null);
        bizChatroomInfoUI.finish();
    }
}
