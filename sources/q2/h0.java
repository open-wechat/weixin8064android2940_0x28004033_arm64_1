package q2;

/* loaded from: classes12.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f332396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(w wVar) {
        super(0);
        this.f332396d = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        w wVar = this.f332396d;
        int i16 = 0;
        wVar.D = 0;
        k1.i iVarR = wVar.r();
        int i17 = iVarR.f285542f;
        if (i17 > 0) {
            Object[] objArr = iVarR.f285540d;
            int i18 = 0;
            do {
                w wVar2 = (w) objArr[i18];
                wVar2.C = wVar2.B;
                wVar2.B = Integer.MAX_VALUE;
                wVar2.f332501z.f332432d = false;
                if (wVar2.E == e0.InLayoutBlock) {
                    wVar2.E = e0.NotUsed;
                }
                i18++;
            } while (i18 < i17);
        }
        wVar.I.b0().e();
        k1.i iVarR2 = wVar.r();
        int i19 = iVarR2.f285542f;
        if (i19 > 0) {
            Object[] objArr2 = iVarR2.f285540d;
            do {
                w wVar3 = (w) objArr2[i16];
                if (wVar3.C != wVar3.B) {
                    wVar.D();
                    wVar.u();
                    if (wVar3.B == Integer.MAX_VALUE) {
                        wVar3.A();
                    }
                }
                n0 n0Var = wVar3.f332501z;
                n0Var.f332433e = n0Var.f332432d;
                i16++;
            } while (i16 < i19);
        }
        return oh5.f0.f319900a;
    }
}
