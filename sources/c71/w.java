package c71;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;

/* loaded from: classes14.dex */
public class w implements i1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19982a;

    public w(AppBrandVideoView appBrandVideoView) {
        this.f19982a = appBrandVideoView;
    }

    @Override // c71.i1
    public void a(int i16) {
        this.f19982a.u(i16, false);
    }

    @Override // c71.i1
    public void b() {
        int i16 = AppBrandVideoView.f78608x1;
        this.f19982a.o("onSeekPre", new Object[0]);
    }
}
