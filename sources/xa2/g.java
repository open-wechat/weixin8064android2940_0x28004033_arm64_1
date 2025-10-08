package xa2;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class g extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f421856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar) {
        super(2);
        this.f421856d = jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            this.f421856d.f421843g.j();
        }
        return f0.f319900a;
    }
}
