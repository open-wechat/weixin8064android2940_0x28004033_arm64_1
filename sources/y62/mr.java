package y62;

import wq4.rv1;

/* loaded from: classes.dex */
public final class mr extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pr f431281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rv1 f431282e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr(pr prVar, rv1 rv1Var) {
        super(0);
        this.f431281d = prVar;
        this.f431282e = rv1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f431282e.getString(4);
        if (string == null) {
            string = "";
        }
        pr prVar = this.f431281d;
        prVar.b4(3, string);
        prVar.a4("clickClose", false);
        return oh5.f0.f319900a;
    }
}
