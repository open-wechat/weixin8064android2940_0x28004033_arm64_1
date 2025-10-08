package com.tencent.mm.feature.emoji;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.storage.emotion.EmojiInfo;

@cv4.b
/* loaded from: classes10.dex */
public final class m0 extends bv4.w implements com.tencent.mm.feature.emoji.api.w5 {
    public yp.j aa(IEmojiInfo emojiInfo, yp.p pVar) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        return up.h.f374649a.e((EmojiInfo) emojiInfo, pVar);
    }

    public void da(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        up.h hVar = up.h.f374649a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiLoader", "removeTask: ".concat(key), null);
        zp.f fVar = (zp.f) up.h.f374650b.remove(key);
        if (fVar != null) {
            pj0.o oVar = up.h.f374651c;
            oVar.getClass();
            ah0.v.V(new pj0.l(oVar, fVar));
        }
    }
}
