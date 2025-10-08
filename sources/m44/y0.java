package m44;

import wq4.c6;

/* loaded from: classes2.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f302598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f302599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f302600f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f302601g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(String str, int i16, String str2, long j16) {
        super(0);
        this.f302598d = str;
        this.f302599e = i16;
        this.f302600f = str2;
        this.f302601g = j16;
    }

    @Override // di5.a
    public Object invoke() {
        c6 c6Var = new c6();
        c6Var.f396182d = this.f302598d;
        c6Var.f396184f = this.f302599e;
        c6Var.f396183e = this.f302600f;
        c6Var.f396185g = this.f302601g;
        return c6Var;
    }
}
