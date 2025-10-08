package dd1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m71.i f210214d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m71.i iVar) {
        super(1);
        this.f210214d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.r doOrAddPendingAction = (m71.r) obj;
        kotlin.jvm.internal.o.g(doOrAddPendingAction, "$this$doOrAddPendingAction");
        doOrAddPendingAction.w(this.f210214d);
        return f0.f319900a;
    }
}
