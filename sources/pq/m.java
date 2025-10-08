package pq;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.m2;
import s65.a1;

/* loaded from: classes10.dex */
public final class m implements yp.q {

    /* renamed from: a */
    public final /* synthetic */ String f329762a;

    /* renamed from: b */
    public final /* synthetic */ IEmojiInfo f329763b;

    /* renamed from: c */
    public final /* synthetic */ n f329764c;

    public m(String str, IEmojiInfo iEmojiInfo, n nVar) {
        this.f329762a = str;
        this.f329763b = iEmojiInfo;
        this.f329764c = nVar;
    }

    @Override // yp.q
    public void a(int i16, IEmojiInfo emojiInfo, Object obj) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        String str = this.f329762a;
        if (i16 == -1) {
            m2.s("MicroMsg.EmoticonBoardNativeViewCallbackHandler", "failed to load cover for emoticon: " + str, null);
            return;
        }
        if (i16 == 1) {
            String strI0 = this.f329763b.i0();
            if (strI0 == null) {
                strI0 = "";
            }
            if (strI0.length() == 0) {
                m2.s("MicroMsg.EmoticonBoardNativeViewCallbackHandler", "cannot get cover path for emoticon: " + str, null);
            } else {
                m2.j("MicroMsg.EmoticonBoardNativeViewCallbackHandler", "on selected emoticon: " + str + ", path: " + strI0, null);
                a1.f(new l(this.f329764c, str, strI0));
            }
        }
    }
}
