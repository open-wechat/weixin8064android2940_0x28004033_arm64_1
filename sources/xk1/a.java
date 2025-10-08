package xk1;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f424353d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d0 d0Var) {
        super(1);
        this.f424353d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        return Boolean.valueOf(this.f424353d.Y0(str));
    }
}
