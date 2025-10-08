package dd1;

import oh5.f0;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f210224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f210225e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(float f16, float f17) {
        super(1);
        this.f210224d = f16;
        this.f210225e = f17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.r doOrAddPendingAction = (m71.r) obj;
        kotlin.jvm.internal.o.g(doOrAddPendingAction, "$this$doOrAddPendingAction");
        doOrAddPendingAction.c(this.f210224d, this.f210225e);
        return f0.f319900a;
    }
}
