package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes4.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338681d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338681d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        String str = com.tencent.mm.smiley.p0.f182850f;
        String str2 = str + "_temp";
        w6.S(str2, w6.O(str, 0, 2097152));
        w6.c(str2, str);
        EmojiDebugUI emojiDebugUI = this.f338681d;
        m2.j(emojiDebugUI.e, "make new emoji not entire finish", null);
        co.a.makeText((Context) emojiDebugUI, (CharSequence) "done", 0).show();
        return oh5.f0.f319900a;
    }
}
