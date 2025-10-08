package dd1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f210211d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z16) {
        super(1);
        this.f210211d = z16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.r doOrAddPendingAction = (m71.r) obj;
        kotlin.jvm.internal.o.g(doOrAddPendingAction, "$this$doOrAddPendingAction");
        doOrAddPendingAction.setMute(this.f210211d);
        return f0.f319900a;
    }
}
