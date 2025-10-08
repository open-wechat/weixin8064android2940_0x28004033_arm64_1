package ej2;

/* loaded from: classes12.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dj2.m f221792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(dj2.m mVar) {
        super(1);
        this.f221792d = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dj2.m it = (dj2.m) obj;
        kotlin.jvm.internal.o.g(it, "it");
        dj2.m mVar = this.f221792d;
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.Z1, mVar.Z1) && it.f214971x == mVar.f214971x && it.M1 == mVar.M1);
    }
}
