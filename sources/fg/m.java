package fg;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import com.tencent.magicbrush.MBRuntime;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7.e f228854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f228855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f228856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageDecodeConfig f228857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MBRuntime f228858h;

    public m(MBRuntime mBRuntime, u7.e eVar, String str, Object obj, ImageDecodeConfig imageDecodeConfig) {
        this.f228858h = mBRuntime;
        this.f228854d = eVar;
        this.f228855e = str;
        this.f228856f = obj;
        this.f228857g = imageDecodeConfig;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f228858h.f30017a != 0) {
            MBRuntime mBRuntime = this.f228858h;
            mBRuntime.nativeNotifyImageDecoded(mBRuntime.f30017a, this.f228855e, this.f228856f, this.f228857g);
            return;
        }
        u7.e eVar = this.f228854d;
        Object obj = this.f228856f;
        ((t7.c) eVar).getClass();
        if (obj != null) {
            ((IBitmap) obj).recycle();
        }
    }
}
