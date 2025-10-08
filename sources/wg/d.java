package wg;

import android.os.Handler;

/* loaded from: classes11.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f391849d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f391850e;

    /* renamed from: f, reason: collision with root package name */
    public int f391851f;

    /* renamed from: g, reason: collision with root package name */
    public final String f391852g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f391853h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f391854i;

    public d(t tVar, String action, boolean z16) {
        kotlin.jvm.internal.o.g(action, "action");
        this.f391854i = tVar;
        this.f391852g = action;
        this.f391853h = z16;
        this.f391849d = new Handler(tVar.m().getLooper());
        this.f391851f = 1;
    }

    public final void a() {
        synchronized (this) {
            vi.j.f("Matrix.battery.LifeCycle", "ChargeStatusRestore cancel", new Object[0]);
            this.f391849d.removeCallbacksAndMessages(null);
            if (this.f391850e) {
                this.f391854i.getClass();
            }
            this.f391850e = false;
            this.f391854i.f391885h = null;
        }
    }

    public final int b(int i16) {
        if (i16 <= 1) {
            return i16;
        }
        return b(i16 - 2) + b(i16 - 1);
    }

    public final void c() {
        synchronized (this) {
            if (this.f391850e) {
                vi.j.f("Matrix.battery.LifeCycle", "ChargeStatusRestore post: already running", new Object[0]);
                return;
            }
            this.f391851f = 1;
            this.f391850e = true;
            long jB = b(1) * 1000;
            vi.j.f("Matrix.battery.LifeCycle", "ChargeStatusRestore post: round=" + this.f391851f + ", delayMs=" + jB + ", action=" + this.f391852g, new Object[0]);
            this.f391849d.postDelayed(this, jB);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wg.d.run():void");
    }
}
