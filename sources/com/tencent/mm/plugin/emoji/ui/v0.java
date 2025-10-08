package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.autogen.mmdata.rpt.EmoticonBoardReddotNotificationStruct;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.f7;

/* loaded from: classes10.dex */
public final class v0 implements mu1.p0 {

    /* renamed from: a */
    public final /* synthetic */ EmojiDesignerPackInfoUI f92713a;

    public v0(EmojiDesignerPackInfoUI emojiDesignerPackInfoUI) {
        this.f92713a = emojiDesignerPackInfoUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mu1.p0
    public void a(mu1.m holder, int i16, mu1.n0 n0Var) {
        boolean z16;
        pt1.i iVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (n0Var != null && ((z16 = n0Var instanceof mu1.m0)) && (holder instanceof ot1.x)) {
            mu1.m0 m0Var = z16 ? (mu1.m0) n0Var : null;
            if (m0Var == null || (iVar = m0Var.f307045a) == null) {
                return;
            }
            iq.d dVar = iq.d.f271881a;
            EmoticonBoardReddotNotificationStruct emoticonBoardReddotNotificationStruct = iq.d.f271882b;
            emoticonBoardReddotNotificationStruct.p(iVar.f330604c.f239852d);
            dVar.a(3);
            emoticonBoardReddotNotificationStruct.p("");
            EmojiDesignerPackInfoUI emojiDesignerPackInfoUI = this.f92713a;
            mu1.b0 b0Var = emojiDesignerPackInfoUI.f92365g;
            if (b0Var != null) {
                b0Var.f306981d = (mu1.q0) holder;
            }
            if (b0Var != null) {
                b0Var.f306986i = new ku1.u0(emojiDesignerPackInfoUI.getLifecycle(), emojiDesignerPackInfoUI.f92365g);
            }
            mu1.b0 b0Var2 = emojiDesignerPackInfoUI.f92365g;
            if (b0Var2 != null) {
                b0Var2.b();
            }
        }
    }

    @Override // mu1.o0
    public void b(mu1.m holder, int i16, mu1.n0 n0Var) {
        boolean z16;
        pt1.i iVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (n0Var == null || !((z16 = n0Var instanceof mu1.m0))) {
            return;
        }
        mu1.m0 m0Var = z16 ? (mu1.m0) n0Var : null;
        if (m0Var == null || (iVar = m0Var.f307045a) == null) {
            return;
        }
        f7 f7Var = iVar.f330604c;
        String str = f7Var.f239852d;
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        hu1.a0 a0Var = new hu1.a0(str, null, iVar);
        a0Var.f383223f = 106;
        a0Var.f383170a = 69;
        a0Var.f383225h = true;
        EmojiDesignerPackInfoUI emojiDesignerPackInfoUI = this.f92713a;
        String stringExtra = emojiDesignerPackInfoUI.getIntent().getStringExtra("to_talker_name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        a0Var.f383224g = stringExtra;
        com.tencent.mm.sdk.platformtools.c2.c(emojiDesignerPackInfoUI.getIntent(), "from_appbrand_ui", false);
        iq.d dVar = iq.d.f271881a;
        EmoticonBoardReddotNotificationStruct emoticonBoardReddotNotificationStruct = iq.d.f271882b;
        emoticonBoardReddotNotificationStruct.p(f7Var.f239852d);
        dVar.a(4);
        emoticonBoardReddotNotificationStruct.p("");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12740, 4, "", "", "", 69, 69);
        hu1.r.f265228a.a(emojiDesignerPackInfoUI.getContext(), a0Var);
    }
}
