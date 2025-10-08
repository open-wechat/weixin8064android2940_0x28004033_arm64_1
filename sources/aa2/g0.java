package aa2;

import android.content.res.Resources;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f2020d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(q0 q0Var) {
        super(2);
        this.f2020d = q0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String focusId = (String) obj2;
        kotlin.jvm.internal.o.g(focusId, "focusId");
        this.f2020d.R(zBooleanValue, focusId);
        return oh5.f0.f319900a;
    }
}
