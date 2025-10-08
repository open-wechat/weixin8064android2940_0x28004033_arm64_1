package od2;

import qb2.fd;

/* loaded from: classes3.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f318219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(int[] iArr) {
        super(1);
        this.f318219d = iArr;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fd it = (fd) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(ph5.z.D(this.f318219d, it.getType()));
    }
}
