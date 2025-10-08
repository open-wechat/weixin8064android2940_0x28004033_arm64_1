package wp0;

import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import oh5.f0;
import pq0.k0;
import wq4.a72;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f394146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f394147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(k0 k0Var, q qVar) {
        super(1);
        this.f394146d = k0Var;
        this.f394147e = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        GeographicInfo geographicInfoB = mr0.h.b((a72) obj);
        k0 k0Var = this.f394146d;
        k0Var.x(geographicInfoB);
        this.f394147e.J3().Q3(k0Var.f329847a, null);
        return f0.f319900a;
    }
}
