package d1;

import j1.u2;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f207391d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f207392e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(u2 u2Var, di5.a aVar) {
        super(0);
        this.f207391d = u2Var;
        this.f207392e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(((Boolean) this.f207391d.getValue()).booleanValue() || ((Boolean) this.f207392e.invoke()).booleanValue());
    }
}
