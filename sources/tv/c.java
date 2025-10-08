package tv;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.modelbase.n1;
import uv.e0;

@cv4.b
/* loaded from: classes7.dex */
public final class c extends bv4.w implements e0 {
    public n1 aa(int i16, String session_id, String from_username, String to_username, IEmojiInfo emoji, long j16, String talker) {
        kotlin.jvm.internal.o.g(session_id, "session_id");
        kotlin.jvm.internal.o.g(from_username, "from_username");
        kotlin.jvm.internal.o.g(to_username, "to_username");
        kotlin.jvm.internal.o.g(emoji, "emoji");
        kotlin.jvm.internal.o.g(talker, "talker");
        return new pl1.b(i16, session_id, from_username, to_username, emoji, j16, talker);
    }
}
