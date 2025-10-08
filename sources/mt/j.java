package mt;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import rd5.t0;
import rd5.u0;

/* loaded from: classes11.dex */
public final class j extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k f306543d;

    /* renamed from: e */
    public final /* synthetic */ int f306544e;

    /* renamed from: f */
    public final /* synthetic */ long f306545f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, int i16, long j16) {
        super(0);
        this.f306543d = kVar;
        this.f306544e = i16;
        this.f306545f = j16;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f306543d;
        l lVar = kVar.f306550e;
        if (lVar == null) {
            k kVar2 = this.f306543d;
            u0 u0Var = t0.f344539d;
            i iVar = new i(this.f306543d);
            long j16 = this.f306545f;
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            de5.c cVarW = t0Var.w(iVar, j16, null);
            o.f(cVarW, "computeDelay(...)");
            kVar2.f306550e = new l(cVarW, this.f306544e);
        } else if (lVar.f306552b >= this.f306544e) {
            m2.j(kVar.d(), "delayTask:" + this.f306543d.f306550e + " exist, ignore", null);
        } else {
            m2.j(kVar.d(), "delayTask:" + this.f306543d.f306550e + " exist, cancel", null);
            lVar.f306551a.cancel(false);
            k kVar22 = this.f306543d;
            u0 u0Var2 = t0.f344539d;
            i iVar2 = new i(this.f306543d);
            long j162 = this.f306545f;
            t0 t0Var2 = (t0) u0Var2;
            t0Var2.getClass();
            de5.c cVarW2 = t0Var2.w(iVar2, j162, null);
            o.f(cVarW2, "computeDelay(...)");
            kVar22.f306550e = new l(cVarW2, this.f306544e);
        }
        return f0.f319900a;
    }
}
