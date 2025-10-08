package fj4;

import bv4.n0;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.feature.emoji.r3;
import com.tencent.mm.ipcinvoker.r;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lfj4/f;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/api/IEmojiInfo;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class f implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IEmojiInfo data = (IEmojiInfo) obj;
        kotlin.jvm.internal.o.g(data, "data");
        ((r3) ((o6) n0.c(o6.class))).Ma(data, false, new e(rVar));
    }
}
