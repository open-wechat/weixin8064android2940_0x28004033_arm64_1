package xp;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: a */
    public static final e f425762a = new e(null);

    public final void a(EmojiInfo emojiInfo, di5.l lVar) {
        if (x8.K0(emojiInfo.field_thumbUrl)) {
            m2.j("MicroMsg.EmojiCoverFetcher", "loadDataImp: load by gif " + emojiInfo.getMd5(), null);
            up.h.f374649a.f(emojiInfo, false, new g(emojiInfo, lVar));
            return;
        }
        m2.j("MicroMsg.EmojiCoverFetcher", "loadDataImp: load by url " + emojiInfo.getMd5(), null);
        yu0.b bVarA = new xt1.b().a(emojiInfo.field_thumbUrl);
        if ((bVarA != null ? bVarA.f439714c : null) == null) {
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        } else {
            vp.c.f385283a.b(emojiInfo.getMd5(), x.C(bVarA.f439714c));
            w6.S(emojiInfo.i0(), bVarA.f439714c);
            if (lVar != null) {
                lVar.invoke(Boolean.TRUE);
            }
        }
    }
}
