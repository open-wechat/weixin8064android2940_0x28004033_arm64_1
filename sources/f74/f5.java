package f74;

import com.tencent.mm.plugin.ting.TingPlayerHalfProfileDialogFragment;

/* loaded from: classes9.dex */
public final class f5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingPlayerHalfProfileDialogFragment f226689d;

    public f5(TingPlayerHalfProfileDialogFragment tingPlayerHalfProfileDialogFragment) {
        this.f226689d = tingPlayerHalfProfileDialogFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f226689d.dismissAllowingStateLoss();
    }
}
