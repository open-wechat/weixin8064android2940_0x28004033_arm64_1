package jd;

import java.util.concurrent.ExecutionException;

/* loaded from: classes8.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f279306d;

    public v(o oVar) {
        this.f279306d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() throws ExecutionException, InterruptedException {
        o oVar = this.f279306d;
        oVar.M();
        oVar.f279265f.setOnConfigurationChangedListener(null);
    }
}
