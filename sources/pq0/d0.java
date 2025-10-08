package pq0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f329802d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(a0 a0Var) {
        super(1);
        this.f329802d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lq0.e eVar;
        r segmentVM = (r) obj;
        kotlin.jvm.internal.o.g(segmentVM, "segmentVM");
        m2.j("TimelineViewModelEditingState", "generalEditing did select : " + segmentVM, null);
        a0 a0Var = this.f329802d;
        boolean zB = kotlin.jvm.internal.o.b(segmentVM, a0Var.n());
        bg.m mVar = segmentVM.f329849c;
        if (!zB) {
            a0Var.l(segmentVM);
            segmentVM.f329851e = lq0.b.f299245e;
            int iOrdinal = mVar.ordinal();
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
        } else if (segmentVM.m()) {
            if (c0.f329800a[mVar.ordinal()] == 1) {
                r rVarN = a0Var.n();
                if ((rVarN != null ? rVarN.f329851e : null) == lq0.b.f299245e) {
                    a0Var.O(a0Var.z() ? lq0.e.f299257f : lq0.e.f299260i);
                    a0Var.v(segmentVM);
                }
            } else {
                a0Var.O(a0Var.z() ? lq0.e.f299257f : lq0.e.f299260i);
                a0Var.v(segmentVM);
            }
        }
        return oh5.f0.f319900a;
    }
}
