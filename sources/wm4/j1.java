package wm4;

/* loaded from: classes6.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f393799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f393800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(int i16, int i17) {
        super(1);
        this.f393799d = i16;
        this.f393800e = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q3 it = (q3) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f393906b == this.f393799d && it.f393907c == this.f393800e);
    }
}
