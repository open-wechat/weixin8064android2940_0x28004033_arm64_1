package cb5;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ q f21969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(q qVar) {
        super(1);
        this.f21969d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        q qVar = this.f21969d;
        qVar.f21982f.setAlpha(fi5.d.b(fFloatValue));
        qVar.f21977a.invalidate();
        return oh5.f0.f319900a;
    }
}
