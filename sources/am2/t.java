package am2;

/* loaded from: classes2.dex */
public final class t extends e {

    /* renamed from: c */
    public final em2.b f4473c;

    /* renamed from: d */
    public final fm2.c f4474d;

    /* renamed from: e */
    public final boolean f4475e;

    /* renamed from: f */
    public final int f4476f;

    /* renamed from: g */
    public final long f4477g;

    /* renamed from: h */
    public final int f4478h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(em2.b feedItem, fm2.c comment, boolean z16, int i16, j jVar) {
        super(jVar);
        kotlin.jvm.internal.o.g(feedItem, "feedItem");
        kotlin.jvm.internal.o.g(comment, "comment");
        this.f4473c = feedItem;
        this.f4474d = comment;
        this.f4475e = z16;
        this.f4476f = i16;
        this.f4477g = feedItem.a();
        this.f4478h = i16;
    }

    public String toString() {
        return "action_" + this.f4473c.f222085f + '_' + this.f4474d.y0() + '_' + this.f4475e + '_' + this.f4476f;
    }
}
