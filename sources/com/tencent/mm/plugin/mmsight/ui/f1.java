package com.tencent.mm.plugin.mmsight.ui;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes13.dex */
public class f1 implements om0.m {

    /* renamed from: a */
    public final /* synthetic */ String f140529a;

    /* renamed from: b */
    public final /* synthetic */ long f140530b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.sight.base.b f140531c;

    /* renamed from: d */
    public final /* synthetic */ l1 f140532d;

    public f1(l1 l1Var, String str, long j16, com.tencent.mm.plugin.sight.base.b bVar) {
        this.f140532d = l1Var;
        this.f140529a = str;
        this.f140530b = j16;
        this.f140531c = bVar;
    }

    @Override // om0.m
    public void b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "mediaCodecRemuxer remux onFinish", null);
        Object obj = a2.D;
        synchronized (obj) {
            int i16 = 0;
            try {
                obj.notifyAll();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMSightVideoEditor", e16, "wait mediaCodecRemuxer error", new Object[0]);
            }
            if (x8.K0(str)) {
                x3.h(new d1(this));
                com.tencent.mm.plugin.mmsight.segment.h1.a(this.f140532d.f140564e.f140480m.a());
                return;
            }
            if (x8.K0(this.f140532d.f140564e.f140490w)) {
                w6.x(this.f140529a, str);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f140530b;
            boolean z16 = true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "doRemuxVideo used %sms", Long.valueOf(jElapsedRealtime));
            com.tencent.mm.plugin.mmsight.segment.h1.b(1, jElapsedRealtime);
            this.f140532d.f140564e.A = w6.q(str);
            a2 a2Var = this.f140532d.f140564e;
            y63.b bVar = a2Var.f140493z;
            int i17 = a2Var.f140471d;
            if (i17 < 0 || a2Var.f140472e <= 0) {
                z16 = false;
            }
            bVar.f432391g = z16;
            bVar.f432388d = a2Var.f140472e - i17;
            com.tencent.mm.plugin.sight.base.b bVar2 = this.f140531c;
            if (bVar2 != null) {
                i16 = bVar2.f152630a;
            }
            bVar.f432387c = i16;
            x3.h(new e1(this));
        }
    }
}
