package ne;

import com.tencent.skyline.IRouteDoneCallback;

/* loaded from: classes8.dex */
public final /* synthetic */ class w$$c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IRouteDoneCallback f310674d;

    public /* synthetic */ w$$c(IRouteDoneCallback iRouteDoneCallback) {
        this.f310674d = iRouteDoneCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f310674d.onDone();
    }
}
