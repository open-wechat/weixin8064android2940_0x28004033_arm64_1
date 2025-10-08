package xi1;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import iw1.d0;
import iw1.e0;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final y f424021d = new y();

    public y() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = a0.f423968a;
        boolean z16 = true;
        if (!((Boolean) ((oh5.n) a0.f423972e).getValue()).booleanValue() && ((r4) ((oh5.n) a0.f423969b).getValue()).n("BizTimeLineTestMode", 0) != 1) {
            boolean z17 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_open_biz_time_line_test, 0) == 1;
            m2.j("MicroMsg.TestBiz", "test biz open " + a0Var, null);
            if (!z17) {
                z16 = false;
            }
        }
        return Boolean.valueOf(z16);
    }
}
