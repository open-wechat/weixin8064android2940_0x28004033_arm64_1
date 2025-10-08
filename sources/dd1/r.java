package dd1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f210222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(double d16) {
        super(1);
        this.f210222d = d16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.r doOrAddPendingAction = (m71.r) obj;
        kotlin.jvm.internal.o.g(doOrAddPendingAction, "$this$doOrAddPendingAction");
        doOrAddPendingAction.n(this.f210222d);
        return f0.f319900a;
    }
}
