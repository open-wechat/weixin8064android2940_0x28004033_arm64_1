package sf2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class h1 implements j5 {

    /* renamed from: d */
    public final FinderObject f355383d;

    public h1(FinderObject finderObject) {
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        this.f355383d = finderObject;
    }

    public final FinderObject a() {
        return this.f355383d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof h1 ? (h1) obj : null) == null || ((h1) obj).f355383d.getId() != getItemId()) ? -1 : 0;
    }

    public boolean equals(Object obj) {
        h1 h1Var = obj instanceof h1 ? (h1) obj : null;
        return h1Var != null && h1Var.f355383d.getId() == this.f355383d.getId();
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355383d.getId();
    }

    @Override // c75.c
    public int h() {
        return 2004;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("liveItem:");
        StringBuilder sb7 = new StringBuilder("[nickname:");
        FinderObject finderObject = this.f355383d;
        sb7.append(j42.w.k(finderObject.getNickname(), 0, 0, 3, null));
        sb7.append(",feedId:");
        sb7.append(finderObject.getId());
        sb7.append(",liveId:");
        jp1 liveInfo = finderObject.getLiveInfo();
        sb7.append(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null);
        sb7.append(",friendLikeCount:");
        sb7.append(finderObject.getFriendLikeCount());
        sb7.append(']');
        sb6.append(sb7.toString());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
