package j45;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276843d;

    public q(VASActivity vASActivity) {
        this.f276843d = vASActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276843d.onVASBackPressedDispatcherCallback();
    }
}
