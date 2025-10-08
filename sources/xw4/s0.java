package xw4;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatroomInfoUI;

/* loaded from: classes7.dex */
public class s0 implements cu0.l {

    /* renamed from: a */
    public final /* synthetic */ BizChatroomInfoUI f428122a;

    public s0(BizChatroomInfoUI bizChatroomInfoUI) {
        this.f428122a = bizChatroomInfoUI;
    }

    @Override // cu0.l
    public void a(cu0.k kVar) {
        if (kVar == null || kVar.f206054c == null) {
            return;
        }
        long j16 = kVar.f206053b;
        BizChatroomInfoUI bizChatroomInfoUI = this.f428122a;
        if (j16 != bizChatroomInfoUI.f186354q || kVar.f206052a == cu0.j.DELETE) {
            return;
        }
        m2.j("MicroMsg.BizChatroomInfoUI", "bizChatExtension bizChat change", null);
        bizChatroomInfoUI.f186363z = x2.ya().G0(bizChatroomInfoUI.f186354q);
        bizChatroomInfoUI.onDataChanged();
    }
}
