package n2;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f308234d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar) {
        super(1);
        this.f308234d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i2.a e16 = (i2.a) obj;
        o.g(e16, "e");
        if (e16 instanceof d) {
            return (Boolean) this.f308234d.invoke(e16);
        }
        throw new IllegalStateException("FocusAwareEvent is dispatched to the wrong FocusAwareParent.".toString());
    }
}
