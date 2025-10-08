package bv4;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class d0 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ View f18369d;

    public d0(e0 e0Var, View view) {
        this.f18369d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        m2.j("MicroMsg.ServiceManager", "[+] onGlobalLayout called.", null);
        this.f18369d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (n0.g()) {
            Handler handler = n0.f18410m;
            handler.removeCallbacks(n0.f18414q);
            Runnable runnable = n0.f18413p;
            handler.removeCallbacks(runnable);
            handler.postAtFrontOfQueue(runnable);
            n0.f18398a.unregisterActivityLifecycleCallbacks(n0.f18415r);
        }
    }
}
