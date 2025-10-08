package ls0;

/* loaded from: classes15.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f300097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f300098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.camstudio.t f300099f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(f2 f2Var, String str, com.tencent.maas.camstudio.t tVar) {
        super(1);
        this.f300097d = f2Var;
        this.f300098e = str;
        this.f300099f = tVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f300097d.f299567e.l(this.f300098e, this.f300099f, new g1(it));
        return oh5.f0.f319900a;
    }
}
