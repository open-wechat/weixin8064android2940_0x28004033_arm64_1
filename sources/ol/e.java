package ol;

import android.app.Application;
import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class e implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f320399d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f320400e;

    public e(i iVar, View view) {
        this.f320400e = iVar;
        this.f320399d = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        m2.j("MicroMsg.FirstScreenArrangement2", "[+] onGlobalLayout called.", null);
        this.f320399d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        synchronized (this.f320400e.f320408c) {
            i iVar = this.f320400e;
            h hVar = iVar.f320406a;
            Application application = iVar.f320408c[0];
            hVar.getClass();
            application.unregisterActivityLifecycleCallbacks(hVar);
            hVar.f320404e.f320407b.removeCallbacks(hVar);
        }
        this.f320400e.f320407b.a();
    }
}
