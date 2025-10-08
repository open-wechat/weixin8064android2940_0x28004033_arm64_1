package p41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;

/* loaded from: classes8.dex */
public class g implements t63.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCameraView f324148a;

    public g(AppBrandCameraView appBrandCameraView) {
        this.f324148a = appBrandCameraView;
    }

    @Override // t63.c
    public void a(byte[] bArr, int i16, int i17) {
        m mVar = this.f324148a.f75654h;
        if (mVar != null) {
            mVar.a(bArr, i16, i17);
        }
    }
}
