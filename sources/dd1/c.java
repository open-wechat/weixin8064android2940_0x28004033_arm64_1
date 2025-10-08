package dd1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m71.g f210207d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m71.g gVar) {
        super(1);
        this.f210207d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.r doOrAddPendingAction = (m71.r) obj;
        kotlin.jvm.internal.o.g(doOrAddPendingAction, "$this$doOrAddPendingAction");
        doOrAddPendingAction.j(this.f210207d);
        return f0.f319900a;
    }
}
