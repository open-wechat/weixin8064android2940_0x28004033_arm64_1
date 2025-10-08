package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338686d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338686d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        bq.a aVar = bq.b.f17317a;
        sp.e eVar = sp.s.f357824e;
        aVar.a("/sdcard/temp/emoji-anim.xml", eVar);
        m2.j(this.f338686d.e, "anim version " + eVar.f357781b, null);
        return oh5.f0.f319900a;
    }
}
