package tg;

import com.tencent.matrix.battery.accumulate.persist.FlattParcelable;

/* loaded from: classes11.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlattParcelable f364308d;

    public n(FlattParcelable flattParcelable) {
        this.f364308d = flattParcelable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FlattParcelable flattParcelable = this.f364308d;
        flattParcelable.lock(new m(flattParcelable));
    }
}
