package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338585d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        new jq.t(1, null).a();
        co.a.makeText((Context) this.f338585d, (CharSequence) "done", 0).show();
        return oh5.f0.f319900a;
    }
}
