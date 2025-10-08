package xa2;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class b extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f421837d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(2);
        this.f421837d = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n92.d dVar;
        ((Boolean) obj).booleanValue();
        if (((Boolean) obj2).booleanValue() && (dVar = this.f421837d.f421845i) != null) {
            dVar.a();
        }
        return f0.f319900a;
    }
}
