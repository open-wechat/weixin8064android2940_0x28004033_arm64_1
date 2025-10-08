package xj2;

import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;

/* loaded from: classes3.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f424216d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(s0 s0Var) {
        super(1);
        this.f424216d = s0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        s0 s0Var = this.f424216d;
        s0Var.getClass();
        ah0.v.V(new r0(it, "FinderProfileLiveUserPageLoader", s0Var));
        return oh5.f0.f319900a;
    }
}
