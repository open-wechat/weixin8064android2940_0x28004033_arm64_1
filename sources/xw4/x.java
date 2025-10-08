package xw4;

import com.tencent.mm.ui.bizchat.BizChatFavUI;
import com.tencent.mm.ui.q9;
import nt0.x1;

/* loaded from: classes7.dex */
public class x implements q9 {

    /* renamed from: a */
    public final /* synthetic */ BizChatFavUI f428130a;

    public x(BizChatFavUI bizChatFavUI) {
        this.f428130a = bizChatFavUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
        BizChatFavUI bizChatFavUI = this.f428130a;
        String str = bizChatFavUI.f186328i;
        ((o53.a) u0Var).getClass();
        bizChatFavUI.setMMTitle(x1.c(str));
        if (bizChatFavUI.f186326g.getCount() <= 0) {
            bizChatFavUI.f186324e.setVisibility(0);
            bizChatFavUI.f186325f.setVisibility(8);
        } else {
            bizChatFavUI.f186324e.setVisibility(8);
            bizChatFavUI.f186325f.setVisibility(0);
        }
    }
}
