package c71;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes14.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f19963d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19964e;

    public q(AppBrandVideoView appBrandVideoView, String str) {
        this.f19964e = appBrandVideoView;
        this.f19963d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        x3.h(new p(this, com.tencent.mm.sdk.platformtools.x.z(this.f19963d, 1, -1)));
    }
}
