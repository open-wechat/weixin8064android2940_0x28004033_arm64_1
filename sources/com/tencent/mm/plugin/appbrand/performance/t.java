package com.tencent.mm.plugin.appbrand.performance;

import android.os.Looper;
import android.view.Choreographer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;

/* loaded from: classes8.dex */
public class t implements Choreographer.FrameCallback {

    /* renamed from: d */
    public Choreographer f82282d;

    /* renamed from: g */
    public long f82285g;

    /* renamed from: i */
    public u f82287i;

    /* renamed from: n */
    public final ts4.a f82289n;

    /* renamed from: e */
    public long f82283e = 0;

    /* renamed from: f */
    public int f82284f = 0;

    /* renamed from: h */
    public boolean f82286h = false;

    /* renamed from: m */
    public volatile double f82288m = 0.0d;

    public t() {
        ts4.a aVar = new ts4.a(2, new Runnable() { // from class: com.tencent.mm.plugin.appbrand.performance.t$$a
            @Override // java.lang.Runnable
            public final void run() {
                t tVar = this.f82290d;
                Choreographer choreographer = tVar.f82282d;
                Objects.requireNonNull(choreographer);
                choreographer.postFrameCallback(tVar);
            }
        });
        this.f82289n = aVar;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            this.f82282d = Choreographer.getInstance();
            aVar.b();
        } else {
            x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.performance.t$$b
                @Override // java.lang.Runnable
                public final void run() {
                    t tVar = this.f82291d;
                    tVar.getClass();
                    tVar.f82282d = Choreographer.getInstance();
                    tVar.f82289n.b();
                }
            });
        }
        this.f82285g = 200L;
    }

    public void a() {
        if (this.f82286h) {
            return;
        }
        this.f82286h = true;
        boolean z16 = x8.f182599a;
        m2.j("FPSMetronome", "[start] stack:%s", new c4());
        this.f82289n.b();
    }

    public void b() {
        if (this.f82286h) {
            this.f82289n.a();
            this.f82286h = false;
            this.f82283e = 0L;
            this.f82284f = 0;
            boolean z16 = x8.f182599a;
            m2.j("FPSMetronome", "[stop] stack:%s", new c4());
            Choreographer choreographer = this.f82282d;
            if (choreographer != null) {
                choreographer.removeFrameCallback(this);
            }
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j16) {
        if (this.f82286h) {
            long j17 = j16 / 1000000;
            long j18 = this.f82283e;
            if (j18 > 0) {
                long j19 = j17 - j18;
                this.f82284f = this.f82284f + 1;
                if (j19 > this.f82285g) {
                    double d16 = (r2 * 1000) / j19;
                    if (d16 >= 60.0d) {
                        d16 = 60.0d;
                    }
                    this.f82283e = j17;
                    this.f82284f = 0;
                    this.f82288m = d16;
                    u uVar = this.f82287i;
                    if (uVar != null) {
                        c cVar = (c) uVar;
                        if (Math.round(cVar.f82235a.f82246f) != Math.round(d16)) {
                            cVar.f82235a.f82246f = d16;
                            h.e(cVar.f82235a.f82244d, 303, Math.round(cVar.f82235a.f82246f) + " fps");
                            f fVar = cVar.f82235a;
                            m.a(fVar.f82245e, "Hardware", "FPS", fVar.f82246f);
                        }
                    }
                }
            } else {
                this.f82283e = j17;
            }
        }
        if (this.f82286h) {
            this.f82282d.postFrameCallback(this);
        }
    }
}
