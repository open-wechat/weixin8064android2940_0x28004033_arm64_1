package ls0;

import com.tencent.maas.moviecomposing.segments.GeographicInfo;

/* loaded from: classes15.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f300100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GeographicInfo f300101e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(f2 f2Var, GeographicInfo geographicInfo) {
        super(1);
        this.f300100d = f2Var;
        this.f300101e = geographicInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f300100d.f299566d.P(this.f300101e, new i1(it));
        return oh5.f0.f319900a;
    }
}
