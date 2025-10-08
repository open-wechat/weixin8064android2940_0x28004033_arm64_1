package cp0;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f204818d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(i1 i1Var) {
        super(1);
        this.f204818d = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJTime time = (MJTime) obj;
        kotlin.jvm.internal.o.g(time, "time");
        this.f204818d.G3().h4(new ao0.w(2L, time), true, 2L);
        return oh5.f0.f319900a;
    }
}
