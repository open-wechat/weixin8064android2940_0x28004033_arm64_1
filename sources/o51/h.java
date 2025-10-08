package o51;

import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f316567d;

    /* renamed from: e, reason: collision with root package name */
    public int f316568e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandLivePusherView f316569f;

    public h(AppBrandLivePusherView appBrandLivePusherView) {
        this.f316569f = appBrandLivePusherView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f316568e++;
        m2.j("MicroMsg.AppBrandLivePusherView", "[CheckRotateTask] number=" + this.f316568e + "  senorAngle=" + this.f316567d, null);
        AppBrandLivePusherView appBrandLivePusherView = this.f316569f;
        int rotationAngle = appBrandLivePusherView.getRotationAngle();
        if (rotationAngle == this.f316567d) {
            appBrandLivePusherView.c(rotationAngle);
        } else if (this.f316568e < 8) {
            appBrandLivePusherView.f76735e.postDelayed(this, 250L);
        }
    }
}
