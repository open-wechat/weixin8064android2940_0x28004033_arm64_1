package uu4;

import com.tencent.mm.storage.emotion.EmojiIPSetInfo;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public final class h extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f376128f = {l0.getCreateSQLs(EmojiIPSetInfo.f183365w, "EmojiIPSetInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f376129d;

    /* renamed from: e, reason: collision with root package name */
    public final mn0.i f376130e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i0 db6) {
        super(db6, EmojiIPSetInfo.f183365w, "EmojiIPSetInfo", null);
        kotlin.jvm.internal.o.g(db6, "db");
        g gVar = EmojiIPSetInfo.f183364v;
        this.f376129d = db6;
        this.f376130e = new mn0.i(100);
    }

    public final void G0(EmojiIPSetInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        this.f376130e.put(info.field_key, info);
        super.replace(info);
    }

    public final EmojiIPSetInfo x0(String str) {
        if (str == null) {
            return null;
        }
        mn0.i iVar = this.f376130e;
        EmojiIPSetInfo emojiIPSetInfo = (EmojiIPSetInfo) iVar.get(str);
        if (emojiIPSetInfo != null) {
            return emojiIPSetInfo;
        }
        EmojiIPSetInfo emojiIPSetInfo2 = new EmojiIPSetInfo();
        emojiIPSetInfo2.field_key = str;
        super.get(emojiIPSetInfo2, getPrimaryKey());
        String str2 = emojiIPSetInfo2.field_title;
        EmojiIPSetInfo emojiIPSetInfo3 = str2 == null || str2.length() == 0 ? null : emojiIPSetInfo2;
        if (emojiIPSetInfo3 != null) {
            iVar.put(emojiIPSetInfo3.field_key, emojiIPSetInfo3);
        }
        return emojiIPSetInfo3;
    }
}
