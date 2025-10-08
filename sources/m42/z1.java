package m42;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Table;

/* loaded from: classes9.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ int f302452d;

    /* renamed from: e */
    public final /* synthetic */ long f302453e;

    /* renamed from: f */
    public final /* synthetic */ boolean f302454f;

    /* renamed from: g */
    public final /* synthetic */ a2 f302455g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(int i16, long j16, boolean z16, a2 a2Var) {
        super(1);
        this.f302452d = i16;
        this.f302453e = j16;
        this.f302454f = z16;
        this.f302455g = a2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i16 = this.f302452d - iIntValue;
        long j16 = i16;
        long j17 = this.f302453e;
        boolean z16 = j16 >= j17;
        if (z16) {
            boolean z17 = this.f302454f;
            a2 a2Var = this.f302455g;
            if (z17) {
                eo5.p pVar = eo5.p.f222559a;
                int i17 = a2Var.f302218b.f302442d;
                if (i17 > 0) {
                    try {
                        ((Table) ((oh5.n) eo5.p.f222570l).getValue()).deleteObjects(ad0.e.f2486d.eq(i17).and(ad0.e.f2487e.eq(iIntValue)));
                    } catch (Exception e16) {
                        m2.s("Finder.WCFinderWCDB", "deleteTimeItem actionType=" + i17 + " time=" + iIntValue + " fail, " + e16.getMessage(), null);
                    }
                }
            }
            if (((Boolean) ((oh5.n) a2Var.f302220d).getValue()).booleanValue()) {
                m2.j(a2Var.f302219c, "(debug) drop out of date item " + a2Var.f302218b + ",time pass=" + i16 + ",dropDuration=" + j17, null);
            }
        }
        return Boolean.valueOf(z16);
    }
}
