package sh1;

/* loaded from: classes7.dex */
public final class r3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ph1.u f356376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(ph1.u uVar) {
        super(1);
        this.f356376d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String auxIndex = ((fs2.w) obj).f233145e;
        kotlin.jvm.internal.o.f(auxIndex, "auxIndex");
        return Boolean.valueOf(!this.f356376d.contains(auxIndex));
    }
}
