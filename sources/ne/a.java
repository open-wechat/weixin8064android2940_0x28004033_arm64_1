package ne;

import com.tencent.skyline.IBootstrapDoneCallback;

/* loaded from: classes8.dex */
public final class a implements IBootstrapDoneCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f310510a;

    public a(Runnable runnable) {
        this.f310510a = runnable;
    }

    @Override // com.tencent.skyline.IBootstrapDoneCallback
    public void onDone() {
        this.f310510a.run();
    }
}
