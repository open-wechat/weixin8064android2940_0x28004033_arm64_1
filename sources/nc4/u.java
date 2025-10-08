package nc4;

import oh5.f0;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f309984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(z zVar) {
        super(1);
        this.f309984d = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        z zVar = this.f309984d;
        di5.p pVar = zVar.f310006j;
        if (pVar != null) {
            pVar.invoke(Integer.valueOf(iIntValue), zVar.f310007k);
        }
        return f0.f319900a;
    }
}
