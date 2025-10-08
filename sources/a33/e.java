package a33;

import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(2);
        this.f926d = gVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String errMsg = (String) obj2;
        o.g(errMsg, "errMsg");
        g gVar = this.f926d;
        if (iIntValue == 0) {
            gVar.r().invoke(gVar.k());
        } else {
            gVar.r().invoke(gVar.h(iIntValue, errMsg));
        }
        return f0.f319900a;
    }
}
