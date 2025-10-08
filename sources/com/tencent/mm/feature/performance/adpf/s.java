package com.tencent.mm.feature.performance.adpf;

import android.os.Handler;
import com.tencent.mm.feature.performance.adpf.IAdpfState;

/* loaded from: classes10.dex */
public final class s extends com.tencent.matrix.lifecycle.h {

    /* renamed from: e */
    public oh5.l f63533e;

    /* renamed from: f */
    public Handler f63534f;

    /* renamed from: a */
    public final oh5.g f63529a = oh5.h.a(r.f63524d);

    /* renamed from: b */
    public final oh5.g f63530b = oh5.h.a(k.f63491d);

    /* renamed from: c */
    public final oh5.g f63531c = oh5.h.a(j.f63485d);

    /* renamed from: d */
    public final s f63532d = this;

    /* renamed from: g */
    public final oh5.g f63535g = oh5.h.a(new m(this));

    /* renamed from: h */
    public final oh5.g f63536h = oh5.h.a(new q(this));

    public final void a() {
        synchronized (this.f63532d) {
            a2.a().removeCallbacks((Runnable) ((oh5.n) this.f63535g).getValue());
            Handler handler = this.f63534f;
            if (handler != null) {
                handler.removeCallbacks((p) ((oh5.n) this.f63536h).getValue());
            }
            this.f63533e = null;
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        ((IAdpfState.IMutableAdpfState) ((oh5.n) this.f63529a).getValue()).turnOnSync();
        a();
        synchronized (this.f63532d) {
            a2.a().postDelayed((Runnable) ((oh5.n) this.f63535g).getValue(), 10000L);
        }
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        ((IAdpfState.IMutableAdpfState) ((oh5.n) this.f63529a).getValue()).turnOffSync();
        a();
    }
}
