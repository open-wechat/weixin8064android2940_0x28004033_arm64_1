package ww0;

import com.tencent.mm.msgsubscription.util.CompatProcessTask;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CompatProcessTask f417748d;

    public g(CompatProcessTask compatProcessTask) {
        this.f417748d = compatProcessTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f417748d.d();
    }
}
