package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338636d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() throws Throwable {
        String str = pu4.i.f330809d + "preview/";
        w6.f(str);
        w6.v(str);
        w6.R("/sdcard/temp/sticker/output.zip", str);
        ou4.j jVar = new ou4.j();
        kotlin.jvm.internal.o.g(str, "<set-?>");
        jVar.f322570c = str;
        jVar.f322568a = "preview";
        jVar.c(str);
        ou4.j jVar2 = new ou4.j();
        jVar2.f322570c = str;
        jVar2.b(str);
        m2.j(this.f338636d.e, "pack: " + jVar.f322578k.size() + ", " + jVar2.f322578k.size(), null);
        return oh5.f0.f319900a;
    }
}
