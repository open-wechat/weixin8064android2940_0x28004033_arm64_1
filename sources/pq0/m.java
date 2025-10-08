package pq0;

import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes6.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f329827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f329828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, MJTimeRange mJTimeRange) {
        super(1);
        this.f329827d = oVar;
        this.f329828e = mJTimeRange;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float[] decibels = (float[]) obj;
        kotlin.jvm.internal.o.g(decibels, "decibels");
        o oVar = this.f329827d;
        oVar.f329837t = this.f329828e;
        oVar.f329836s = mr0.t.a(decibels, 0.0f, 0.714f, 1, null);
        return oh5.f0.f319900a;
    }
}
