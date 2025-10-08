package sf2;

import wq4.a81;
import wq4.i86;

/* loaded from: classes2.dex */
public final class e1 implements c75.c, com.tencent.mm.plugin.finder.feed.model.internal.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final a81 f355321d;

    /* renamed from: e, reason: collision with root package name */
    public final String f355322e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f355323f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f355324g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f355325h;

    /* renamed from: i, reason: collision with root package name */
    public i86 f355326i;

    public e1(a81 likeObj, String feedID) {
        kotlin.jvm.internal.o.g(likeObj, "likeObj");
        kotlin.jvm.internal.o.g(feedID, "feedID");
        this.f355321d = likeObj;
        this.f355322e = feedID;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return Long.hashCode(this.f355321d.getLong(2));
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
