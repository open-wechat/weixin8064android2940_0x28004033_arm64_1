package ww0;

import com.tencent.mm.msgsubscription.util.CompatProcessTask;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CompatProcessTask f417747d;

    public f(CompatProcessTask compatProcessTask) {
        this.f417747d = compatProcessTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f417747d.c();
    }
}
