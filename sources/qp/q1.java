package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;

/* loaded from: classes10.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338665d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        String string = com.tencent.mm.sdk.platformtools.b0.a().toString();
        EmojiInfo emojiInfo = new EmojiInfo();
        emojiInfo.field_md5 = string;
        r4.f().c().R0(emojiInfo);
        ((cu1.h) ((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).aa()).V(this.f338665d, emojiInfo, 0, "");
        return oh5.f0.f319900a;
    }
}
