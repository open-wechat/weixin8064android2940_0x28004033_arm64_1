package r35;

import ah0.v;
import android.app.Activity;

/* loaded from: classes3.dex */
public final class b implements Activity.ScreenCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f341835a;

    public b(e eVar) {
        this.f341835a = eVar;
    }

    @Override // android.app.Activity.ScreenCaptureCallback
    public final void onScreenCaptured() {
        v.J(null, new a(this.f341835a));
    }
}
