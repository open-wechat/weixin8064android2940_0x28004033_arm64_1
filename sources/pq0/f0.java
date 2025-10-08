package pq0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f329820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(a0 a0Var) {
        super(1);
        this.f329820d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lq0.e eVar;
        r segmentVM = (r) obj;
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        m2.j("TimelineViewModelEditingState", "Skimming did select : " + segmentVM, null);
        a0 a0Var = this.f329820d;
        a0Var.l(segmentVM);
        segmentVM.f329851e = lq0.b.f299245e;
        int iOrdinal = segmentVM.f329849c.ordinal();
        if (iOrdinal == 1) {
            eVar = lq0.e.f299256e;
        } else if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
            switch (iOrdinal) {
                case 10:
                    eVar = lq0.e.f299260i;
                    break;
                case 11:
                case 12:
                    eVar = lq0.e.f299259h;
                    break;
                default:
                    eVar = lq0.e.f299260i;
                    break;
            }
        } else {
            eVar = lq0.e.f299257f;
        }
        a0Var.O(eVar);
        return oh5.f0.f319900a;
    }
}
