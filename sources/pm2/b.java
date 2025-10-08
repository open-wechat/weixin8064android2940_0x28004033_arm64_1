package pm2;

import kotlin.jvm.internal.e0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f328808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f328809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f328810f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f328811g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e0 e0Var, f fVar, int i16, int i17) {
        super(1);
        this.f328808d = e0Var;
        this.f328809e = fVar;
        this.f328810f = i16;
        this.f328811g = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f328808d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            f fVar = this.f328809e;
            fVar.f328838h.getLocalId();
            fVar.o((this.f328810f + fFloatValue) / this.f328811g);
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}
