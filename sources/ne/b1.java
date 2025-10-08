package ne;

import com.tencent.skyline.jni.ISkylineResourceLoader;

/* loaded from: classes8.dex */
public final class b1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c1 f310524d;

    /* renamed from: e */
    public final /* synthetic */ String f310525e;

    /* renamed from: f */
    public final /* synthetic */ ISkylineResourceLoader.ResourceLoadCallback f310526f;

    public b1(c1 c1Var, String str, ISkylineResourceLoader.ResourceLoadCallback resourceLoadCallback) {
        this.f310524d = c1Var;
        this.f310525e = str;
        this.f310526f = resourceLoadCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte[] bArrLoadResource = this.f310524d.loadResource(this.f310525e);
        ISkylineResourceLoader.ResourceLoadCallback resourceLoadCallback = this.f310526f;
        if (resourceLoadCallback != null) {
            resourceLoadCallback.onResourceLoaded(bArrLoadResource);
        }
    }
}
