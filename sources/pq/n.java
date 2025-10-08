package pq;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.w5;
import com.tencent.mm.feature.emoji.m0;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class n implements i8 {

    /* renamed from: a, reason: collision with root package name */
    public di5.l f329765a;

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        if (iEmojiInfo != null) {
            String md52 = iEmojiInfo.getMd5();
            kotlin.jvm.internal.o.d(md52);
            if (md52.length() == 0) {
                m2.s("MicroMsg.EmoticonBoardNativeViewCallbackHandler", "selected emoticon with empty md5", null);
                return;
            }
            w5 w5Var = (w5) n0.c(w5.class);
            m mVar = new m(md52, iEmojiInfo, this);
            ((m0) w5Var).getClass();
            up.h.f374649a.c((EmojiInfo) iEmojiInfo, mVar);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
    }
}
