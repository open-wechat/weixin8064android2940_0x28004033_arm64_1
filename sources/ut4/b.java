package ut4;

import bq.t;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.mmdata.rpt.RelatedEmoticonActionStruct;
import com.tencent.mm.storage.emotion.EmojiInfo;
import java.util.ArrayList;
import ru1.m;

/* loaded from: classes10.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f375638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f375639e;

    public b(long j16, ArrayList arrayList) {
        this.f375638d = j16;
        this.f375639e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RelatedEmoticonActionStruct relatedEmoticonActionStruct = new RelatedEmoticonActionStruct();
        relatedEmoticonActionStruct.f57034d = c.f375640a;
        relatedEmoticonActionStruct.f57035e = 3L;
        EmojiInfo emojiInfo = c.f375641b;
        relatedEmoticonActionStruct.r(emojiInfo != null ? emojiInfo.field_groupId : null);
        EmojiInfo emojiInfo2 = c.f375641b;
        relatedEmoticonActionStruct.q(emojiInfo2 != null ? emojiInfo2.getMd5() : null);
        relatedEmoticonActionStruct.f57040j = this.f375638d;
        relatedEmoticonActionStruct.f57041k = 4L;
        relatedEmoticonActionStruct.f57038h = relatedEmoticonActionStruct.b("Pid", "", true);
        relatedEmoticonActionStruct.f57039i = relatedEmoticonActionStruct.b("Md5", "", true);
        relatedEmoticonActionStruct.f57042l = relatedEmoticonActionStruct.b("IsFree2", "", true);
        relatedEmoticonActionStruct.f57043m = relatedEmoticonActionStruct.b("Type2", "", true);
        relatedEmoticonActionStruct.f57044n = relatedEmoticonActionStruct.b("IsLocal2", "", true);
        for (IEmojiInfo iEmojiInfo : this.f375639e) {
            relatedEmoticonActionStruct.f57038h = relatedEmoticonActionStruct.b("Pid", relatedEmoticonActionStruct.f57038h + iEmojiInfo.getGroupId() + '#', true);
            relatedEmoticonActionStruct.f57039i = relatedEmoticonActionStruct.b("Md5", relatedEmoticonActionStruct.f57039i + iEmojiInfo.getMd5() + '#', true);
            relatedEmoticonActionStruct.f57042l = relatedEmoticonActionStruct.b("IsFree2", relatedEmoticonActionStruct.f57042l + iEmojiInfo.x1() + '#', true);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(relatedEmoticonActionStruct.f57044n);
            sb6.append(t.g().j(iEmojiInfo) ? "2" : "1");
            sb6.append('#');
            relatedEmoticonActionStruct.f57044n = relatedEmoticonActionStruct.b("IsLocal2", sb6.toString(), true);
            if (m.o(iEmojiInfo)) {
                relatedEmoticonActionStruct.f57043m = relatedEmoticonActionStruct.b("Type2", relatedEmoticonActionStruct.f57043m + "1#", true);
            } else {
                relatedEmoticonActionStruct.f57043m = relatedEmoticonActionStruct.b("Type2", relatedEmoticonActionStruct.f57043m + "2#", true);
            }
        }
        relatedEmoticonActionStruct.p(c.f375642c);
        relatedEmoticonActionStruct.k();
    }
}
