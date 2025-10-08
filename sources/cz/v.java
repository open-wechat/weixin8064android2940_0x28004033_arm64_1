package cz;

import android.os.Looper;
import com.tencent.mm.autogen.events.EcsWeShopIndexEvent;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f206979d;

    public v(f0 f0Var) {
        this.f206979d = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f206979d.getClass();
        new EcsWeShopIndexEvent().b(Looper.getMainLooper());
    }
}
