package dz0;

/* loaded from: classes9.dex */
public final class u7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f217431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.k0 f217432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u7(androidx.lifecycle.y yVar, androidx.lifecycle.k0 k0Var) {
        super(0);
        this.f217431d = yVar;
        this.f217432e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.extension.reddot.k9.N0.observe(this.f217431d, this.f217432e);
        ((rd5.t0) rd5.t0.f344539d).B(new t7(this.f217431d, this.f217432e));
        return oh5.f0.f319900a;
    }
}
