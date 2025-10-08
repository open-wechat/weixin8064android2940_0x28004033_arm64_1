package t7;

import com.github.henryye.nativeiv.BaseImageDecodeService;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final Object f361926d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageDecodeConfig f361927e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f361928f;

    /* renamed from: g, reason: collision with root package name */
    public final c f361929g = new c();

    public d(BaseImageDecodeService baseImageDecodeService, Object obj, ImageDecodeConfig imageDecodeConfig) {
        this.f361926d = obj;
        this.f361927e = imageDecodeConfig;
        this.f361928f = new WeakReference(baseImageDecodeService);
    }

    @Override // java.lang.Runnable
    public void run() {
        WeakReference weakReference = this.f361928f;
        if (weakReference.get() == null) {
            return;
        }
        BaseImageDecodeService baseImageDecodeService = (BaseImageDecodeService) weakReference.get();
        Object obj = this.f361926d;
        ImageDecodeConfig imageDecodeConfig = this.f361927e;
        ((BaseImageDecodeService) weakReference.get()).mCompactDecodeEventListener.a(obj.toString(), baseImageDecodeService.loadBitmapSync(obj, imageDecodeConfig), this.f361929g, imageDecodeConfig);
    }
}
