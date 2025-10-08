package ta0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f362771d;

    /* renamed from: e */
    public final /* synthetic */ int f362772e;

    /* renamed from: f */
    public final /* synthetic */ long f362773f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, int i16, long j16) {
        super(0);
        this.f362771d = kVar;
        this.f362772e = i16;
        this.f362773f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f362771d;
        l lVar = kVar.f362778e;
        if (lVar == null) {
            k kVar2 = this.f362771d;
            u0 u0Var = t0.f344539d;
            i iVar = new i(this.f362771d);
            long j16 = this.f362773f;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            de5.c cVarW = t0Var.w(iVar, j16, null);
            kotlin.jvm.internal.o.f(cVarW, "computeDelay(...)");
            kVar2.f362778e = new l(cVarW, this.f362772e);
        } else if (lVar.f362780b >= this.f362772e) {
            m2.j(kVar.d(), "delayTask:" + this.f362771d.f362778e + " exist, ignore", null);
        } else {
            m2.j(kVar.d(), "delayTask:" + this.f362771d.f362778e + " exist, cancel", null);
            lVar.f362779a.cancel(false);
            k kVar22 = this.f362771d;
            u0 u0Var2 = t0.f344539d;
            i iVar2 = new i(this.f362771d);
            long j162 = this.f362773f;
            t0 t0Var2 = (t0) u0Var2;
            t0Var2.getClass();
            de5.c cVarW2 = t0Var2.w(iVar2, j162, null);
            kotlin.jvm.internal.o.f(cVarW2, "computeDelay(...)");
            kVar22.f362778e = new l(cVarW2, this.f362772e);
        }
        return f0.f319900a;
    }
}
