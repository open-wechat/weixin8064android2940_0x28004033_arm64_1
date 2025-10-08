package sp;

import com.tencent.mm.autogen.mmdata.rpt.MagicEmojiTriggerStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.component.c8;
import com.tencent.mm.ui.chatting.component.j8;
import j23.e0;
import oh5.f0;
import p23.r0;

/* loaded from: classes8.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f357784d;

    public h(m mVar) {
        this.f357784d = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar;
        f0 f0Var;
        m mVar = this.f357784d;
        c cVar = mVar.f357804k;
        if (cVar == null || cVar.f357778d == null || (fVar = mVar.f357811r) == null) {
            return;
        }
        String msgTalker = mVar.f357795b;
        long j16 = mVar.f357796c;
        String animKey = mVar.f357794a;
        kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
        kotlin.jvm.internal.o.g(animKey, "animKey");
        p pVar = ((o) fVar).f357813a.f357819f;
        if (pVar != null) {
            j8 j8Var = ((c8) pVar).f187168a;
            String str = j8Var.f187575e;
            StringBuilder sb6 = new StringBuilder("onPlayScreenEffect: msgTalker:");
            sb6.append(msgTalker);
            sb6.append(" msg:");
            sb6.append(j16);
            sb6.append(", ");
            d dVar = cVar.f357778d;
            sb6.append(dVar != null ? Integer.valueOf(dVar.f357779b) : null);
            sb6.append(", ");
            d dVar2 = cVar.f357778d;
            sb6.append(dVar2 != null ? Integer.valueOf(dVar2.f357780c) : null);
            sb6.append(", ");
            sb6.append(animKey);
            sb6.append(' ');
            sb6.append(cVar.f357776b);
            m2.j(str, sb6.toString(), null);
            if (j8Var.f187576f) {
                return;
            }
            q15.h hVarI0 = j8Var.i0();
            String emojiKey = cVar.f357776b;
            hVarI0.getClass();
            kotlin.jvm.internal.o.g(emojiKey, "emojiKey");
            m2.j("MicroMsg.MEChattingMgr", "[ME] playEmojiEffect msgId = " + j16 + ", emoji = (" + animKey + ", " + emojiKey + ')', null);
            ek0.b bVarB = s15.a.b(msgTalker, j16, animKey, emojiKey, true, true, hVarI0.f332324i, hVarI0.f332325m);
            if (bVarB != null) {
                String str2 = hVarI0.f332324i.f315270r;
                if (str2 == null) {
                    str2 = "";
                }
                String strA = bVarB.a(1, str2);
                e0 e0Var = hVarI0.f221844f;
                if (e0Var != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    MagicEmojiTriggerStruct magicEmojiTriggerStruct = new MagicEmojiTriggerStruct();
                    magicEmojiTriggerStruct.f56222f = jCurrentTimeMillis;
                    magicEmojiTriggerStruct.f56221e = 7;
                    magicEmojiTriggerStruct.k();
                    r0 r0Var = (r0) e0Var;
                    r0Var.v();
                    r0Var.o("MagicEmojiSent", strA);
                    hVarI0.Q();
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e("MicroMsg.MEChattingMgr", "[ME] playEmojiEffect without biz...", null);
                }
            }
        }
    }
}
