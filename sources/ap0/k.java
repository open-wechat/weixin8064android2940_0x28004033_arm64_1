package ap0;

import oh5.f0;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f8456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar) {
        super(2);
        this.f8456d = mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        op0.c filter = (op0.c) obj2;
        kotlin.jvm.internal.o.g(filter, "filter");
        m.K(this.f8456d, iIntValue, filter);
        return f0.f319900a;
    }
}
