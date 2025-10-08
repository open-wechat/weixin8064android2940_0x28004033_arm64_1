package vt;

import com.tencent.mm.plugin.ball.service.i4;
import rg0.j1;

@cv4.b
/* loaded from: classes13.dex */
public class i0 extends bv4.w implements wt.f0, wt.e0 {

    /* renamed from: d */
    public wt.g0 f385934d = null;

    public zh1.u aa() {
        if (!((vg0.c) j1.p().a()).a()) {
            return (com.tencent.mm.plugin.ball.service.r) com.tencent.mm.plugin.ball.service.r.f87799a.getValue();
        }
        oh5.g gVar = com.tencent.mm.plugin.ball.service.m.f87773c;
        return (com.tencent.mm.plugin.ball.service.m) com.tencent.mm.plugin.ball.service.m.f87773c.getValue();
    }

    public zh1.x da() {
        if (((vg0.c) j1.p().a()).a()) {
            return com.tencent.mm.plugin.ball.service.s.E0();
        }
        synchronized (i4.class) {
            if (i4.f87747a == null) {
                synchronized (i4.class) {
                    i4.f87747a = new i4();
                }
            }
        }
        return i4.f87747a;
    }

    public boolean fa() {
        return da().U();
    }
}
