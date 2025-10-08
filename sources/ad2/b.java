package ad2;

import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2523d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i16) {
        super(1);
        this.f2523d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d it = (d) obj;
        o.g(it, "it");
        Integer num = it.f2527b;
        return Boolean.valueOf(num != null && num.intValue() == this.f2523d);
    }
}
