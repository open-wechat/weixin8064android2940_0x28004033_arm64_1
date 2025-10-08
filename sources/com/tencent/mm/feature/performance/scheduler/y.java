package com.tencent.mm.feature.performance.scheduler;

import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y implements n, di5.l {

    /* renamed from: h, reason: collision with root package name */
    public static final x f63775h = new x(null);

    /* renamed from: i, reason: collision with root package name */
    public static final ArrayList f63776i = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f63777d;

    /* renamed from: e, reason: collision with root package name */
    public final long f63778e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f63779f;

    /* renamed from: g, reason: collision with root package name */
    public volatile de5.c f63780g;

    static {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            a3.f181960a.registerReceiver(new v(), intentFilter);
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.BgScheduler", th6, "", new Object[0]);
        }
    }

    public y(boolean z16, long j16) {
        this.f63777d = z16;
        this.f63778e = j16;
        this.f63779f = z16;
        f63776i.add(this);
    }

    @Override // com.tencent.mm.feature.performance.scheduler.n
    public boolean G0() {
        return this.f63777d ^ this.f63779f;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f63779f = ((Boolean) obj).booleanValue();
        return oh5.f0.f319900a;
    }
}
