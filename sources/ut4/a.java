package ut4;

import bq.t;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.storage.emotion.EmojiInfo;
import ru1.m;

/* loaded from: classes10.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f375636d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f375637e;

    public a(long j16, EmojiInfo emojiInfo) {
        this.f375636d = j16;
        this.f375637e = emojiInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelatedEmoticonActionStruct relatedEmoticonActionStruct = new RelatedEmoticonActionStruct();
        relatedEmoticonActionStruct.f57034d = c.f375640a;
        relatedEmoticonActionStruct.f57035e = 4L;
        EmojiInfo emojiInfo = c.f375641b;
        relatedEmoticonActionStruct.r(emojiInfo != null ? emojiInfo.field_groupId : null);
        EmojiInfo emojiInfo2 = c.f375641b;
        relatedEmoticonActionStruct.q(emojiInfo2 != null ? emojiInfo2.getMd5() : null);
        relatedEmoticonActionStruct.f57040j = this.f375636d;
        relatedEmoticonActionStruct.f57041k = 4L;
        EmojiInfo emojiInfo3 = this.f375637e;
        relatedEmoticonActionStruct.f57038h = relatedEmoticonActionStruct.b("Pid", emojiInfo3.field_groupId, true);
        relatedEmoticonActionStruct.f57039i = relatedEmoticonActionStruct.b("Md5", emojiInfo3.getMd5(), true);
        relatedEmoticonActionStruct.f57042l = relatedEmoticonActionStruct.b("IsFree2", String.valueOf(emojiInfo3.f183371v2), true);
        relatedEmoticonActionStruct.f57044n = relatedEmoticonActionStruct.b("IsLocal2", t.g().j(emojiInfo3) ? "2" : "1", true);
        if (m.o(emojiInfo3)) {
            relatedEmoticonActionStruct.f57043m = relatedEmoticonActionStruct.b("Type2", "1", true);
        } else {
            relatedEmoticonActionStruct.f57043m = relatedEmoticonActionStruct.b("Type2", "2", true);
        }
        relatedEmoticonActionStruct.p(c.f375642c);
        relatedEmoticonActionStruct.k();
    }
}
