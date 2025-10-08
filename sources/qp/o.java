package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f338653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f338654f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(EmojiDebugUI emojiDebugUI, int i16, int i17) {
        super(0);
        this.f338652d = emojiDebugUI;
        this.f338653e = i16;
        this.f338654f = i17;
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText((Context) this.f338652d, (CharSequence) ("errType=" + this.f338653e + ", errCode=" + this.f338654f), 0).show();
        return oh5.f0.f319900a;
    }
}
