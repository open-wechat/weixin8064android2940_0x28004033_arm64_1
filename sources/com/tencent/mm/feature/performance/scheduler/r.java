package com.tencent.mm.feature.performance.scheduler;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class r implements n, di5.l {

    /* renamed from: g, reason: collision with root package name */
    public static final ArrayList f63763g;

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f63764h;

    /* renamed from: d, reason: collision with root package name */
    public final long f63765d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f63766e;

    /* renamed from: f, reason: collision with root package name */
    public volatile de5.c f63767f;

    static {
        q qVar = new q(null);
        f63763g = new ArrayList();
        f63764h = new HashMap();
        try {
            if (wg.t.f391875k == null) {
                synchronized ("Matrix.battery.LifeCycle") {
                    if (wg.t.f391875k == null) {
                        throw new IllegalStateException("Call #init() first!".toString());
                    }
                }
            }
            wg.t tVar = wg.t.f391875k;
            kotlin.jvm.internal.o.d(tVar);
            tVar.b(new o(qVar));
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.BgScheduler", th6, "", new Object[0]);
        }
    }

    public r(long j16) {
        this.f63765d = j16;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f63766e = dh.m.w(context);
        f63764h.put(Long.valueOf(j16), null);
        f63763g.add(this);
    }

    @Override // com.tencent.mm.feature.performance.scheduler.n
    public boolean G0() {
        return this.f63766e;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f63766e = ((Boolean) obj).booleanValue();
        return oh5.f0.f319900a;
    }
}
