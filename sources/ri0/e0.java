package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f346146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f346147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f346148f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(int i16, int i17, j0 j0Var) {
        super(0);
        this.f346146d = i16;
        this.f346147e = i17;
        this.f346148f = j0Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f346147e;
        j0 j0Var = this.f346148f;
        int i17 = this.f346146d;
        if (i17 <= 0 || i16 <= 0) {
            String debugText = "updateDrawSize error:" + i17 + " *" + i16 + ", default:" + j0Var.f() + " x " + j0Var.d();
            kotlin.jvm.internal.o.g(debugText, "debugText");
            m2.j("MicroMsg.LiveCore", debugText, null);
            in0.d dVar = j0Var.f346179m;
            if (dVar != null) {
                dVar.e(null, j0Var.f(), j0Var.d());
            }
        } else {
            String debugText2 = "updateDrawSize:" + i17 + " x " + i16;
            kotlin.jvm.internal.o.g(debugText2, "debugText");
            m2.j("MicroMsg.LiveCore", debugText2, null);
            in0.d dVar2 = j0Var.f346179m;
            if (dVar2 != null) {
                dVar2.e(null, i17, i16);
            }
        }
        return oh5.f0.f319900a;
    }
}
