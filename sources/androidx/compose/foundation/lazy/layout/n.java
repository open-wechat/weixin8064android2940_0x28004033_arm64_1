package androidx.compose.foundation.lazy.layout;

import java.util.LinkedHashMap;
import o2.j2;
import o2.t0;

/* loaded from: classes12.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f6094d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f6095e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(k kVar, di5.p pVar) {
        super(2);
        this.f6094d = kVar;
        this.f6095e = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j2 j2Var = (j2) obj;
        long j16 = ((i3.c) obj2).f266494a;
        kotlin.jvm.internal.o.g(j2Var, "$this$null");
        k kVar = this.f6094d;
        kVar.getClass();
        if (!kotlin.jvm.internal.o.b(j2Var, kVar.f6090d) || !i3.c.b(j16, kVar.f6091e)) {
            kVar.f6090d = j2Var;
            kVar.f6091e = j16;
            ((LinkedHashMap) kVar.f6089c).clear();
        }
        return (t0) this.f6095e.invoke(new s(kVar, j2Var), new i3.c(j16));
    }
}
