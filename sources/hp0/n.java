package hp0;

import oh5.f0;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f263850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar) {
        super(2);
        this.f263850d = qVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        gp0.n data = (gp0.n) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        q qVar = this.f263850d;
        qVar.getSortAdapter().unselectAll();
        qVar.getSortAdapter().x(iIntValue, data);
        di5.l onSegmentClicked = qVar.getOnSegmentClicked();
        if (onSegmentClicked != null) {
            onSegmentClicked.invoke(data.f255126a);
        }
        return f0.f319900a;
    }
}
