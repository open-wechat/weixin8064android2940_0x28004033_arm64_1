package dd1;

import android.view.Surface;
import oh5.f0;

/* loaded from: classes8.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f210223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Surface surface) {
        super(1);
        this.f210223d = surface;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m71.r doOrAddPendingAction = (m71.r) obj;
        kotlin.jvm.internal.o.g(doOrAddPendingAction, "$this$doOrAddPendingAction");
        doOrAddPendingAction.setSurface(this.f210223d);
        return f0.f319900a;
    }
}
