package x92;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes3.dex */
public final class i extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ l f421601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar) {
        super(2);
        this.f421601d = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        l lVar = this.f421601d;
        lVar.f421606y = zBooleanValue;
        lVar.f421605x = iIntValue;
        lVar.D();
        return f0.f319900a;
    }
}
