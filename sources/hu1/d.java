package hu1;

import bv4.n0;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import vj.d7;

/* loaded from: classes7.dex */
public final class d extends d7 implements s {

    /* renamed from: m */
    public final String f265199m;

    /* renamed from: n */
    public final EmojiInfo f265200n;

    /* renamed from: o */
    public final long f265201o;

    public d(String md52, EmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(md52, "md5");
        this.f265199m = md52;
        this.f265200n = emojiInfo;
        this.f265201o = System.currentTimeMillis();
        if (emojiInfo == null) {
            ((com.tencent.mm.feature.emoji.b0) n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
            this.f265200n = r4.f().c().X1(md52);
        }
        this.f383170a = 40;
        EmojiInfo emojiInfo2 = this.f265200n;
        if (emojiInfo2 == null || emojiInfo2.I0()) {
            return;
        }
        emojiInfo2.field_groupId = "";
    }

    @Override // hu1.s
    public boolean a() {
        return false;
    }

    @Override // hu1.s
    public p b() {
        return new e();
    }

    @Override // hu1.s
    public boolean isValid() {
        EmojiInfo emojiInfo;
        String str = this.f265199m;
        if ((str.length() == 0) || (emojiInfo = this.f265200n) == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(str, emojiInfo != null ? emojiInfo.getMd5() : null);
    }
}
