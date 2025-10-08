package tg;

import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;

/* loaded from: classes10.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f364304d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FlattParcelable f364305e;

    public j(String str, long j16, FlattParcelable flattParcelable) {
        this.f364304d = j16;
        this.f364305e = flattParcelable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zn.a.a(1, "accStatsEncodeCost", null, null, String.valueOf(this.f364304d), this.f364305e.getClass().getSimpleName());
    }
}
