package om2;

import kotlin.jvm.internal.e0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f320944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f320945e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f320946f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f320947g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(e0 e0Var, h hVar, int i16, int i17) {
        super(1);
        this.f320944d = e0Var;
        this.f320945e = hVar;
        this.f320946f = i16;
        this.f320947g = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f320944d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            this.f320945e.n((this.f320946f + fFloatValue) / this.f320947g);
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}
