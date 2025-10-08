package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.smiley.f0 f338660d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338661e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(com.tencent.mm.smiley.f0 f0Var, EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338660d = f0Var;
        this.f338661e = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        w6.f("/sdcard/temp/emojiRes/system_emoji_new/");
        w6.v("/sdcard/temp/emojiRes/system_emoji_new/");
        LinkedList emojiDataItems = this.f338660d.f182764d;
        kotlin.jvm.internal.o.f(emojiDataItems, "emojiDataItems");
        Iterator it = emojiDataItems.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            EmojiDebugUI emojiDebugUI = this.f338661e;
            if (!zHasNext) {
                ah0.v.V(new o0(emojiDebugUI));
                return oh5.f0.f319900a;
            }
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            com.tencent.mm.smiley.c cVar = (com.tencent.mm.smiley.c) next;
            boolean z16 = com.tencent.mm.smiley.p0.f182848d;
            com.tencent.mm.smiley.p0 p0Var = com.tencent.mm.smiley.k0.f182819a;
            String str = p0Var.f182855c ? com.tencent.mm.smiley.p0.f182851g : com.tencent.mm.smiley.p0.f182850f;
            com.tencent.mm.smiley.f1 f1Var = cVar.f182743e;
            int i18 = f1Var.f182767d;
            com.tencent.mm.smiley.j0 j0Var = p0Var.f182854b;
            byte[] bArrO = w6.O(str, i18 + (j0Var != null ? j0Var.f182809d : 0), f1Var.f182768e);
            StringBuilder sb6 = new StringBuilder();
            LinkedList codePoints = cVar.f182742d;
            kotlin.jvm.internal.o.f(codePoints, "codePoints");
            int i19 = 0;
            for (Object obj : codePoints) {
                int i26 = i19 + 1;
                if (i19 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                Integer num = (Integer) obj;
                kotlin.jvm.internal.o.d(num);
                sb6.append(Integer.toHexString(num.intValue()));
                if (i19 < codePoints.size() - 1) {
                    sb6.append("-");
                }
                i19 = i26;
            }
            w6.S("/sdcard/temp/emojiRes/system_emoji_new/" + ((Object) sb6) + ".png", bArrO);
            m2.j(emojiDebugUI.e, "emoji item: startPos=" + cVar.f182743e.f182767d + ", size=" + cVar.f182743e.f182768e, null);
            i16 = i17;
        }
    }
}
