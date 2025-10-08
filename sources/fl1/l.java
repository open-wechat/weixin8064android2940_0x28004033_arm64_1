package fl1;

import wq4.kx6;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f231274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar) {
        super(0);
        this.f231274d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f231274d;
        String str = oVar.f231287k;
        if (str != null) {
            return str;
        }
        kx6 kx6VarA = o.a(oVar);
        String str2 = kx6VarA != null ? kx6VarA.f403589w : null;
        return str2 == null ? "" : str2;
    }
}
