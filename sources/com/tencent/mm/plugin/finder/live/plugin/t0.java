package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class t0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f108328p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f108329q;

    /* renamed from: r, reason: collision with root package name */
    public final View f108330r;

    /* renamed from: s, reason: collision with root package name */
    public final ProgressBar f108331s;

    /* renamed from: t, reason: collision with root package name */
    public volatile int f108332t;

    /* renamed from: u, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f108333u;

    /* renamed from: v, reason: collision with root package name */
    public ValueAnimator f108334v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108328p = rootView;
        this.f108329q = (TextView) rootView.findViewById(R.id.eiw);
        this.f108330r = rootView.findViewById(R.id.eiy);
        this.f108331s = (ProgressBar) rootView.findViewById(R.id.eix);
        this.f108333u = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new p0(this));
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (o0.f107666a[status.ordinal()] == 1) {
            ((zd2.w) P0(zd2.w.class)).f444280h.observe(this, new q0(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        this.f108332t = 0;
        this.f108333u.removeMessages(1);
        K0(8);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoTimerPlugin", "showProgressTimerTv", null);
        this.f108329q.setVisibility(0);
        View view = this.f108330r;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdVideoTimerPlugin", "showProgressTimerTv", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAdVideoTimerPlugin", "showProgressTimerTv", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        K0(0);
    }
}
