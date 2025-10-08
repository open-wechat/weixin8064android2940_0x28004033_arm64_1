package om2;

import kotlin.jvm.internal.e0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ e0 f320913d;

    /* renamed from: e */
    public final /* synthetic */ h f320914e;

    /* renamed from: f */
    public final /* synthetic */ int f320915f;

    /* renamed from: g */
    public final /* synthetic */ int f320916g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e0 e0Var, h hVar, int i16, int i17) {
        super(1);
        this.f320913d = e0Var;
        this.f320914e = hVar;
        this.f320915f = i16;
        this.f320916g = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f320913d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            this.f320914e.n((this.f320915f + fFloatValue) / this.f320916g);
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}
