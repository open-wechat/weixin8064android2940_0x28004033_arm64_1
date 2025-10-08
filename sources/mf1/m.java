package mf1;

import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class m extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f304754d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f304755e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(f0 f0Var, o oVar) {
        super(0);
        this.f304754d = f0Var;
        this.f304755e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f304754d.f292775d;
        o oVar = this.f304755e;
        if (i16 != oVar.e()) {
            int i17 = oVar.f304745d;
            if (i17 == 0) {
                oVar.f304745d = 2;
            } else if (i17 == 1) {
                oVar.f304745d = 3;
            }
        }
        return oh5.f0.f319900a;
    }
}
