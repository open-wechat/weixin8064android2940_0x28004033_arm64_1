package md0;

/* loaded from: classes11.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f303921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i16) {
        super(1);
        this.f303921d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r it = (r) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f303916a == this.f303921d);
    }
}
