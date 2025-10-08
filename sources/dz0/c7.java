package dz0;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class c7 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yh0.c f217102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f217103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c7(yh0.c cVar, di5.p pVar) {
        super(3);
        this.f217102d = cVar;
        this.f217103e = pVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent it = (Intent) obj3;
        kotlin.jvm.internal.o.g((d15.v) obj2, "<anonymous parameter 1>");
        kotlin.jvm.internal.o.g(it, "it");
        if (!zBooleanValue) {
            xh0.w.s(this.f217102d, true, false, false, 6, null);
        }
        this.f217103e.invoke(Boolean.valueOf(zBooleanValue), it);
        return oh5.f0.f319900a;
    }
}
