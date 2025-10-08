package nc4;

import oh5.f0;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.p f309914d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(di5.p pVar) {
        super(1);
        this.f309914d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.p pVar = this.f309914d;
        if (zBooleanValue) {
            pVar.invoke(Boolean.TRUE, 4);
        } else {
            pVar.invoke(Boolean.FALSE, 1012);
        }
        return f0.f319900a;
    }
}
