package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338684d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338684d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        mv0.g gVarK = ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).K();
        EmojiDebugUI emojiDebugUI = this.f338684d;
        if (gVarK == null) {
            co.a.makeText((Context) emojiDebugUI, (CharSequence) "eggList null!", 0).show();
        } else {
            int iGa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).ga(37, 5);
            StringBuilder sb6 = new StringBuilder();
            sb6.append("version: " + gVarK.f307229e + " -- " + iGa + '\n');
            LinkedList eggList = gVarK.f307228d;
            kotlin.jvm.internal.o.f(eggList, "eggList");
            sb6.append("list:\n ".concat(ph5.n0.e0(eggList, "\n", null, null, 0, null, w.f338682d, 30, null)));
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(emojiDebugUI);
            r1Var.g(sb6.toString());
            r1Var.a(true);
            r1Var.o();
        }
        return oh5.f0.f319900a;
    }
}
