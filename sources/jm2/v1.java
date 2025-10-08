package jm2;

import com.tencent.mm.plugin.finder.storage.ld0;
import wq4.al2;

/* loaded from: classes2.dex */
public final class v1 extends r {

    /* renamed from: d, reason: collision with root package name */
    public final long f281210d;

    /* renamed from: e, reason: collision with root package name */
    public final String f281211e;

    /* renamed from: f, reason: collision with root package name */
    public final ld0 f281212f;

    /* renamed from: g, reason: collision with root package name */
    public final w1 f281213g;

    /* renamed from: h, reason: collision with root package name */
    public final int f281214h;

    /* renamed from: i, reason: collision with root package name */
    public final al2 f281215i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f281216j;

    /* renamed from: k, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f281217k;

    /* renamed from: l, reason: collision with root package name */
    public final int f281218l;

    /* renamed from: m, reason: collision with root package name */
    public final String f281219m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(long j16, String objectNonceId, ld0 comment, w1 likeType, int i16, h1 h1Var, al2 contextObj, boolean z16, com.tencent.mm.protobuf.g gVar, int i17, String str) {
        super(h1Var);
        kotlin.jvm.internal.o.g(objectNonceId, "objectNonceId");
        kotlin.jvm.internal.o.g(comment, "comment");
        kotlin.jvm.internal.o.g(likeType, "likeType");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f281210d = j16;
        this.f281211e = objectNonceId;
        this.f281212f = comment;
        this.f281213g = likeType;
        this.f281214h = i16;
        this.f281215i = contextObj;
        this.f281216j = z16;
        this.f281217k = gVar;
        this.f281218l = i17;
        this.f281219m = str;
    }

    @Override // jm2.r
    public void a(n1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        super.a(callback);
        new g32.o1(this, this.f281215i).j().K(new u1(this, callback));
    }

    @Override // jm2.r
    public String c() {
        return "id_" + this.f281210d + '_' + this.f281212f.y0() + '_' + this.f281213g + '_' + this.f281214h + '_' + this.f281177c;
    }

    public String toString() {
        return "action_" + this.f281210d + '_' + this.f281212f.y0() + '_' + this.f281213g + '_' + this.f281214h;
    }
}
