package s71;

import c71.s;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import java.util.Objects;

/* loaded from: classes14.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f352742d;

    public a(e eVar) {
        this.f352742d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandVideoView appBrandVideoView = ((s) this.f352742d.f352753e).f19968a;
        Objects.toString(appBrandVideoView.f78634v1);
        if (!appBrandVideoView.B || appBrandVideoView.f78617m.getVisibility() == 0) {
            return;
        }
        appBrandVideoView.f78615i.F();
        if (appBrandVideoView.V) {
            appBrandVideoView.i();
        }
    }
}
