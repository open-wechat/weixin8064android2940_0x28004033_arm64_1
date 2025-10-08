package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;

/* loaded from: classes4.dex */
public final class p implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338657a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f338658b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.l f338659c;

    public p(EmojiDebugUI emojiDebugUI, String str, di5.l lVar) {
        this.f338657a = emojiDebugUI;
        this.f338658b = str;
        this.f338659c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        int i17 = fVar.f66521b;
        EmojiDebugUI emojiDebugUI = this.f338657a;
        m2.j(emojiDebugUI.e, "addEmoji: " + i16 + ", " + i17, null);
        di5.l lVar = this.f338659c;
        if (i16 == 0 && i17 == 0) {
            uu4.l lVarC = r4.f().c();
            String str = this.f338658b;
            EmojiInfo emojiInfoX1 = lVarC.X1(str);
            int i18 = emojiInfoX1.field_catalog;
            ht4.e0 e0Var = EmojiInfo.f183366z2;
            if (i18 != 81) {
                emojiInfoX1.field_catalog = 81;
                emojiInfoX1.field_reserved3 = r4.f().c().c2() + 1;
                r4.f().c().F3(emojiInfoX1);
                r4.f().c().m3(0, ph5.b0.c(str));
            }
            lVar.invoke(Boolean.TRUE);
        } else {
            lVar.invoke(Boolean.FALSE);
            ah0.v.V(new o(emojiDebugUI, i16, i17));
        }
        return oh5.f0.f319900a;
    }
}
