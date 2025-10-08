package jq;

import com.tencent.mm.emoji.sync.EmojiSyncLoaderIPC$EmojiSyncData;

/* loaded from: classes10.dex */
public final class z {
    public z(kotlin.jvm.internal.i iVar) {
    }

    public final b1 a(boolean z16) {
        b1 b1Var = (b1) ((oh5.n) k0.f281947u).getValue();
        if (!z16) {
            b1Var.init();
        }
        return b1Var;
    }

    public final b1 b(boolean z16) {
        b1 b1Var = (b1) ((oh5.n) k0.f281946t).getValue();
        if (!z16) {
            b1Var.init();
        }
        return b1Var;
    }

    public final EmojiSyncLoaderIPC$EmojiSyncData c(int i16) {
        k0 k0Var;
        EmojiSyncLoaderIPC$EmojiSyncData emojiSyncLoaderIPC$EmojiSyncData = new EmojiSyncLoaderIPC$EmojiSyncData();
        emojiSyncLoaderIPC$EmojiSyncData.f61820d = i16;
        if (i16 == 1) {
            b1 b1VarA = a(false);
            kotlin.jvm.internal.o.e(b1VarA, "null cannot be cast to non-null type com.tencent.mm.emoji.sync.EmojiSyncLoader");
            k0Var = (k0) b1VarA;
        } else {
            b1 b1VarB = b(false);
            kotlin.jvm.internal.o.e(b1VarB, "null cannot be cast to non-null type com.tencent.mm.emoji.sync.EmojiSyncLoader");
            k0Var = (k0) b1VarB;
        }
        emojiSyncLoaderIPC$EmojiSyncData.f61821e = k0Var.f281951d;
        emojiSyncLoaderIPC$EmojiSyncData.f61823g = k0Var.f281953f;
        emojiSyncLoaderIPC$EmojiSyncData.f61822f = k0Var.f281952e;
        emojiSyncLoaderIPC$EmojiSyncData.f61824h = k0Var.f281956i;
        return emojiSyncLoaderIPC$EmojiSyncData;
    }
}
