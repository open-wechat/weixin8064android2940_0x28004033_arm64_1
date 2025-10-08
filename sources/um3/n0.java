package um3;

import com.tencent.mm.plugin.rtos.ui.RtosWatchLoginUI;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;

/* loaded from: classes10.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RtosWatchLoginUI f374372d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f374373e;

    public n0(RtosWatchLoginUI rtosWatchLoginUI, int i16) {
        this.f374372d = rtosWatchLoginUI;
        this.f374373e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMProgressLoading mMProgressLoading = this.f374372d.f149261o;
        if (mMProgressLoading == null) {
            return;
        }
        mMProgressLoading.setProgress(this.f374373e);
    }
}
