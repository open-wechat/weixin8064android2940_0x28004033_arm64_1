package f41;

import java.util.TimerTask;

/* loaded from: classes8.dex */
public final class z extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f225853d;

    public z(di5.l lVar) {
        this.f225853d = lVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.f225853d.invoke(Boolean.FALSE);
        cancel();
    }
}
