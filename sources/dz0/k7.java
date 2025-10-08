package dz0;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dc5.f f217251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f217252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(dc5.f fVar, di5.p pVar) {
        super(3);
        this.f217251d = fVar;
        this.f217252e = pVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj3;
        kotlin.jvm.internal.o.g((d15.v) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (!zBooleanValue) {
            Object objK = this.f217251d.k();
            yh0.c cVar = objK instanceof yh0.c ? (yh0.c) objK : null;
            if (cVar != null) {
                xh0.w.s(cVar, true, false, false, 6, null);
            }
        }
        this.f217252e.invoke(Boolean.valueOf(zBooleanValue), intent);
        return oh5.f0.f319900a;
    }
}
