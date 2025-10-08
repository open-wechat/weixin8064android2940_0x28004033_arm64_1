package dz0;

/* loaded from: classes9.dex */
public final class s7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f217375d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.k0 f217376e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(androidx.lifecycle.y yVar, androidx.lifecycle.k0 k0Var) {
        super(0);
        this.f217375d = yVar;
        this.f217376e = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.extension.reddot.k9.M0.observe(this.f217375d, this.f217376e);
        ((rd5.t0) rd5.t0.f344539d).B(new r7(this.f217375d, this.f217376e));
        return oh5.f0.f319900a;
    }
}
