package au0;

/* loaded from: classes10.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f9188d = new b0();

    public b0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.l it = (oh5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder();
        oh5.l lVar = (oh5.l) it.f319907d;
        sb6.append(((a0) lVar.f319907d).f9183a);
        sb6.append(">>");
        sb6.append(((a0) lVar.f319908e).f9183a);
        sb6.append('(');
        sb6.append(((a0) lVar.f319908e).f9185c);
        sb6.append('-');
        sb6.append(((a0) lVar.f319908e).f9186d);
        sb6.append(")=");
        sb6.append(((Number) it.f319908e).longValue());
        sb6.append("ms");
        return sb6.toString();
    }
}
