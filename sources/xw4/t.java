package xw4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.bizchat.BizChatFavUI;

/* loaded from: classes7.dex */
public class t implements cu0.f {

    /* renamed from: d */
    public final /* synthetic */ BizChatFavUI f428123d;

    public t(BizChatFavUI bizChatFavUI) {
        this.f428123d = bizChatFavUI;
    }

    @Override // cu0.f
    public void a(cu0.e eVar) {
        cu0.b bVar;
        if (eVar == null || (bVar = eVar.f206025b) == null) {
            return;
        }
        BizChatFavUI bizChatFavUI = this.f428123d;
        if (bizChatFavUI.f186328i.equals(bVar.field_brandUserName)) {
            m2.j("MicroMsg.BizChatFavUI", "bizChatExtension bizChatConv change", null);
            if (bizChatFavUI.f186330n) {
                bizChatFavUI.f186326g.q();
            }
        }
    }
}
