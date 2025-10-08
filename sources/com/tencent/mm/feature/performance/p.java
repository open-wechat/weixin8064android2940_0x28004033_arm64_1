package com.tencent.mm.feature.performance;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.List;

/* loaded from: classes11.dex */
public final class p implements dh.u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final p f63679a = new p();

    @Override // dh.u0
    public Object apply(Object obj) {
        yg.c3 spl = (yg.c3) obj;
        kotlin.jvm.internal.o.g(spl, "spl");
        vg.f fVar = new vg.f();
        if (!(((Boolean) ((oh5.n) vg.f.f381480g).getValue()).booleanValue() || kotlin.jvm.internal.o.b(vg.f.f381478e, Boolean.TRUE))) {
            r6 r6Var = new r6(z7.a("/sys/class/kgsl/kgsl-3d0/gpubusy"));
            if (r6Var.m()) {
                vg.f.f381479f = 0;
                vg.f.f381478e = Boolean.FALSE;
                String strA = dh.m.a(r6Var.o());
                if (strA != null) {
                    if (!wk5.n0.y(strA, " ", false)) {
                        strA = null;
                    }
                    if (strA != null) {
                        List listB0 = wk5.n0.b0(wk5.n0.q0(strA).toString(), new String[]{" "}, false, 0, 6, null);
                        if (listB0.size() == 2) {
                            long jF1 = x8.F1((String) listB0.get(0), 0L);
                            long jF12 = x8.F1((String) listB0.get(1), 0L);
                            if (jF1 < 0 || jF12 < 0) {
                                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GpuBusySnapshot", "format invalid: ".concat(strA), null);
                            } else {
                                fVar.f381481d = yg.x2.b(Float.valueOf(jF12 == 0 ? 0.0f : yh.b0.e((jF1 * 100.0f) / jF12, 2)));
                            }
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GpuBusySnapshot", "format not match: ".concat(strA), null);
                        }
                    }
                }
            } else {
                String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
                if (com.tencent.matrix.lifecycle.owners.f0.f34152u) {
                    int i16 = vg.f.f381479f + 1;
                    vg.f.f381479f = i16;
                    if (i16 >= 20) {
                        vg.f.f381478e = Boolean.TRUE;
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GpuBusySnapshot", "file not exists: " + r6Var.o() + ", checkCount=" + vg.f.f381479f, null);
            }
        }
        Float f16 = (Float) fVar.f381481d.f436542a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BatteryMonitorService", "onSampling " + spl.f436336g + ' ' + spl.f436330a + ", val = " + f16 + '%', null);
        kotlin.jvm.internal.o.d(f16);
        return f16.floatValue() >= 0.0f ? f16 : yg.c3.f436329o;
    }
}
