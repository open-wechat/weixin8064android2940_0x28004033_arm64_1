package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338683d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338683d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        bq.a aVar = bq.b.f17317a;
        sp.e eVar = sp.s.f357824e;
        aVar.a("/sdcard/temp/emojiRes/emoji-anim.xml", eVar);
        m2.j(this.f338683d.e, "parse anim: " + eVar.f357782c.size(), null);
        return oh5.f0.f319900a;
    }
}
