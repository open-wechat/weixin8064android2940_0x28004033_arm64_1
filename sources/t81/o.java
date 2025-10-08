package t81;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f362306d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(u uVar) {
        super(1);
        this.f362306d = uVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        u uVar = this.f362306d;
        uVar.b().c(-1, -1);
        if (!zBooleanValue) {
            uVar.c(false);
        }
        return oh5.f0.f319900a;
    }
}
