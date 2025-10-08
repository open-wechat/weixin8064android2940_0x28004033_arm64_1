package y15;

import com.tencent.mm.pluginsdk.ui.tools.w3;
import ho4.f;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements f {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f428748d;

    public a(WeakReference videoViewRef) {
        o.g(videoViewRef, "videoViewRef");
        this.f428748d = videoViewRef;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        w3 w3Var = (w3) this.f428748d.get();
        if (w3Var != null) {
            w3Var.setMute(true);
        }
    }

    @Override // ho4.f
    public void onResume() {
        w3 w3Var = (w3) this.f428748d.get();
        if (w3Var != null) {
            w3Var.setMute(false);
        }
    }

    @Override // ho4.f
    public void onStop() {
    }
}
