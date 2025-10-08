package mf1;

import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class l extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f0 f304752d;

    /* renamed from: e */
    public final /* synthetic */ o f304753e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f0 f0Var, o oVar) {
        super(0);
        this.f304752d = f0Var;
        this.f304753e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f304752d.f292775d;
        o oVar = this.f304753e;
        if (i16 != oVar.e()) {
            int i17 = oVar.f304745d;
            if (i17 == 0) {
                oVar.f304745d = 1;
            } else if (i17 == 2) {
                oVar.f304745d = 3;
            }
        }
        return oh5.f0.f319900a;
    }
}
