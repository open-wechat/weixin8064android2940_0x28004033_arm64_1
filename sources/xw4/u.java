package xw4;

import bu0.x2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatFavUI;

/* loaded from: classes7.dex */
public class u implements cu0.l {

    /* renamed from: a */
    public final /* synthetic */ BizChatFavUI f428124a;

    public u(BizChatFavUI bizChatFavUI) {
        this.f428124a = bizChatFavUI;
    }

    @Override // cu0.l
    public void a(cu0.k kVar) {
        if (kVar == null || kVar.f206054c == null) {
            return;
        }
        m2.j("MicroMsg.BizChatFavUI", "bizChatExtension bizChat change", null);
        x2.ya().G0(kVar.f206053b);
        BizChatFavUI bizChatFavUI = this.f428124a;
        if (bizChatFavUI.f186330n) {
            bizChatFavUI.f186326g.q();
        }
    }
}
