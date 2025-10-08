package pv;

import com.tencent.pigeon.biz.BizPersonalCenterNativeToFlutterApi;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class y2 implements j11.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f331034a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f331035b;

    public y2(boolean z16, WeakReference weakReference) {
        this.f331034a = z16;
        this.f331035b = weakReference;
    }

    @Override // j11.z0
    public void a() {
        BizPersonalCenterNativeToFlutterApi bizPersonalCenterNativeToFlutterApi;
        if (!this.f331034a || (bizPersonalCenterNativeToFlutterApi = (BizPersonalCenterNativeToFlutterApi) this.f331035b.get()) == null) {
            return;
        }
        bizPersonalCenterNativeToFlutterApi.requestAcct(true, w2.f331020d);
    }

    @Override // j11.z0
    public void b() {
    }

    @Override // j11.z0
    public void c(String str) {
    }

    @Override // j11.z0
    public void d() {
    }

    @Override // j11.z0
    public void e(boolean z16) {
        BizPersonalCenterNativeToFlutterApi bizPersonalCenterNativeToFlutterApi;
        if (!this.f331034a || (bizPersonalCenterNativeToFlutterApi = (BizPersonalCenterNativeToFlutterApi) this.f331035b.get()) == null) {
            return;
        }
        bizPersonalCenterNativeToFlutterApi.requestAcct(true, x2.f331029d);
    }
}
