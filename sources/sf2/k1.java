package sf2;

import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes.dex */
public final class k1 implements j5 {
    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof k1 ? (k1) obj : null) == null || ((long) obj.hashCode()) != ((long) hashCode())) ? -1 : 0;
    }

    public boolean equals(Object obj) {
        k1 k1Var = obj instanceof k1 ? (k1) obj : null;
        return k1Var != null && ((long) k1Var.hashCode()) == ((long) hashCode());
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return TXLiveConstants.PLAY_EVT_PLAY_PROGRESS;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("MoreLiveListItem");
        sb6.append(hashCode());
        return sb6.toString();
    }
}
