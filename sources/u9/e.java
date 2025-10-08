package u9;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class e implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f371559d;

    public e(l lVar) {
        this.f371559d = lVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        l lVar = this.f371559d;
        float rotation = lVar.f371586s.getRotation();
        if (lVar.f371574g == rotation) {
            return true;
        }
        lVar.f371574g = rotation;
        lVar.getClass();
        v9.d dVar = lVar.f371577j;
        if (dVar == null) {
            return true;
        }
        float f16 = -lVar.f371574g;
        if (f16 == dVar.f380276m) {
            return true;
        }
        dVar.f380276m = f16;
        dVar.invalidateSelf();
        return true;
    }
}
