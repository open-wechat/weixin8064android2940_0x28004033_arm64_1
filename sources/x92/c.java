package x92;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f421582d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar) {
        super(2);
        this.f421582d = hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        h hVar = this.f421582d;
        if (zBooleanValue) {
            hVar.x((int) jLongValue);
            hVar.u();
            hVar.z(jLongValue);
        } else {
            hVar.u();
        }
        return f0.f319900a;
    }
}
