package kq;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class x {

    /* renamed from: a */
    public static final x f293541a = new x();

    /* renamed from: b */
    public static final pj0.o f293542b;

    static {
        pj0.o oVar = new pj0.o(new qj0.g(new qj0.b(20, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "EmojiUpload"));
        f293542b = oVar;
        oVar.g(new w());
    }

    public final void a(EmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        m2.j("MicroMsg.EmojiUploadManager", "addUploadTask: " + emojiInfo.getMd5(), null);
        f293542b.a(new h(emojiInfo));
    }
}
