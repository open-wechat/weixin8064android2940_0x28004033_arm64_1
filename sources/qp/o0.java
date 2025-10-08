package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338655d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338655d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        EmojiDebugUI emojiDebugUI = this.f338655d;
        co.a.makeText((Context) emojiDebugUI, (CharSequence) "done", 0).show();
        m2.j(emojiDebugUI.e, "dump new system emoji , done!", null);
        return oh5.f0.f319900a;
    }
}
