package l65;

/* loaded from: classes5.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f296171d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(long j16) {
        super(1);
        this.f296171d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        d it = (d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f296168a == this.f296171d);
    }
}
