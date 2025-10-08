package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import java.util.LinkedList;
import wm4.h3;
import wm4.i3;
import wm4.p3;

/* loaded from: classes4.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338606d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338606d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        ((kc0.k) ((lc0.a0) bv4.n0.c(lc0.a0.class))).getClass();
        LinkedList NewConfigList = p3.f393891d.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList, "NewConfigList");
        String strE0 = ph5.n0.e0(NewConfigList, "\n\n", null, null, 0, null, i3.f393792d, 30, null);
        StringBuilder sb6 = new StringBuilder("----------cgiInfo----------\n");
        sb6.append(strE0);
        sb6.append("\n\n\n----------localInfo----------\n");
        LinkedList NewConfigList2 = p3.f393890c.f395944d;
        kotlin.jvm.internal.o.f(NewConfigList2, "NewConfigList");
        sb6.append(ph5.n0.e0(NewConfigList2, "\n\n", null, null, 0, null, h3.f393778d, 30, null));
        String string = sb6.toString();
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f338606d);
        r1Var.g(string);
        r1Var.a(true);
        r1Var.o();
        return oh5.f0.f319900a;
    }
}
