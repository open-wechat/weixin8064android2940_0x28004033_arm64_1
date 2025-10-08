package ev0;

import oh5.f0;

/* loaded from: classes11.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f224112d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(t tVar) {
        super(1);
        this.f224112d = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        t tVar = this.f224112d;
        tVar.f224127n += iIntValue;
        tVar.f224123g = true;
        return f0.f319900a;
    }
}
