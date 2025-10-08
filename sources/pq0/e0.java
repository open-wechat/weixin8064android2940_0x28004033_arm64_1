package pq0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f329809d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(a0 a0Var) {
        super(1);
        this.f329809d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r segmentVM = (r) obj;
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        StringBuilder sb6 = new StringBuilder("did select segment not reach here : ");
        sb6.append(segmentVM);
        sb6.append(", state ");
        lq0.e eVar = (lq0.e) this.f329809d.f329794x.getValue();
        sb6.append(eVar != null ? eVar.name() : null);
        m2.s("TimelineViewModelEditingState", sb6.toString(), null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return oh5.f0.f319900a;
    }
}
