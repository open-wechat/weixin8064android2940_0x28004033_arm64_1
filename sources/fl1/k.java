package fl1;

import wq4.kx6;

/* loaded from: classes6.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f231273d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(o oVar) {
        super(0);
        this.f231273d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        o oVar = this.f231273d;
        kx6 kx6VarA = o.a(oVar);
        String str = kx6VarA != null ? kx6VarA.f403587u : null;
        if (str != null) {
            return str;
        }
        String str2 = oVar.f231286j;
        return str2 == null ? "" : str2;
    }
}
