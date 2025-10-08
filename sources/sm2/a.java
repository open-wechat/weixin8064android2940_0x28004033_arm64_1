package sm2;

import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class a extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f357436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f357437e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f357438f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f357439g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e0 e0Var, c cVar, int i16, int i17) {
        super(1);
        this.f357436d = e0Var;
        this.f357437e = cVar;
        this.f357438f = i16;
        this.f357439g = i17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        e0 e0Var = this.f357436d;
        if (fFloatValue - e0Var.f292774d > 0.1f) {
            this.f357437e.k(fFloatValue, this.f357438f, this.f357439g);
            e0Var.f292774d = fFloatValue;
        }
        return f0.f319900a;
    }
}
