package com.tencent.mm.feature.emoji;

import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class q3 implements yp.p {

    /* renamed from: a */
    public final /* synthetic */ r3 f62592a;

    /* renamed from: b */
    public final /* synthetic */ EmojiInfo f62593b;

    public q3(r3 r3Var, EmojiInfo emojiInfo) {
        this.f62592a = r3Var;
        this.f62593b = emojiInfo;
    }

    @Override // yp.p
    public void a(boolean z16) {
        com.tencent.mm.pluginsdk.ui.chat.i8 i8Var;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f62592a.f62610d, "Emoticon loadFile failed.", null);
            return;
        }
        tt4.d dVar = tt4.a.f367003a;
        if (dVar == null || (i8Var = dVar.f255247d) == null) {
            return;
        }
        i8Var.b(this.f62593b);
    }
}
