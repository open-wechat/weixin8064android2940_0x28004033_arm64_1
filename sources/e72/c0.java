package e72;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f219518d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(int i16) {
        super(1);
        this.f219518d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o it = (o) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.type() == this.f219518d);
    }
}
