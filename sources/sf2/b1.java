package sf2;

import wq4.i86;
import wq4.ix0;

/* loaded from: classes2.dex */
public final class b1 implements c75.c, com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final ix0 f355268d;

    /* renamed from: e, reason: collision with root package name */
    public final String f355269e;

    /* renamed from: f, reason: collision with root package name */
    public i86 f355270f;

    public b1(ix0 favInfo, String feedID) {
        kotlin.jvm.internal.o.g(favInfo, "favInfo");
        kotlin.jvm.internal.o.g(feedID, "feedID");
        this.f355268d = favInfo;
        this.f355269e = feedID;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355268d.f401936f != null ? r0.hashCode() : 0;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
