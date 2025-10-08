package com.tencent.mm.feature.performance;

import android.content.Context;
import java.security.SecureRandom;
import tq4.lf;

@cv4.b
/* loaded from: classes11.dex */
public class q1 extends bv4.w implements c70.x2 {

    /* renamed from: d, reason: collision with root package name */
    public ri.m f63688d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f63689e;

    public q1() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = true;
        if (!lf.f366630k) {
            int iN = com.tencent.mm.sdk.platformtools.r4.G().n("clicfg_matrix_new_frame_tracer_switch", 0);
            if (!(iN > 0 && (iN >= 100 || Math.abs(com.tencent.mm.sdk.platformtools.z.f182623h ^ new SecureRandom().nextInt()) % 100 < iN))) {
                z16 = false;
            }
        }
        this.f63689e = z16;
    }

    public void aa(qi.e eVar) {
        ri.m mVar = this.f63688d;
        if (mVar != null && mVar.f346037d) {
            this.f63688d.k(eVar);
            return;
        }
        Object[] objArr = new Object[1];
        ri.m mVar2 = this.f63688d;
        objArr[0] = mVar2 == null ? "null" : Boolean.valueOf(mVar2.f346037d);
        com.tencent.mm.sdk.platformtools.m2.s("FrameTraceService", "register failed, frameTrace=%s", objArr);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        if (this.f63689e) {
            ri.m mVar = new ri.m(com.tencent.mm.sdk.platformtools.i.a(), 42, 24, 9, 3);
            this.f63688d = mVar;
            mVar.g();
            com.tencent.mm.sdk.platformtools.m2.j("FrameTraceService", "frameTracer is started", null);
            if (ml0.e.f305755b == null && ml0.e.f305756c) {
                synchronized (ml0.e.class) {
                    if (ml0.e.f305755b == null) {
                        ml0.e.f305755b = new ml0.e();
                    }
                }
            }
            ml0.e eVar = ml0.e.f305755b;
            if (eVar != null) {
                this.f63688d.k(eVar);
            }
            if (ml0.d.f305752b == null && ml0.d.f305753c) {
                synchronized (ml0.e.class) {
                    if (ml0.d.f305752b == null) {
                        ml0.d.f305752b = new ml0.d();
                    }
                }
            }
            ml0.d dVar = ml0.d.f305752b;
            if (dVar != null) {
                ri.m mVar2 = this.f63688d;
                mVar2.f346067h = dVar;
                mVar2.f346068i = 9;
            }
        }
    }
}
