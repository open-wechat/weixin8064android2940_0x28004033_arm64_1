package xm2;

import android.view.Surface;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class i5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Surface f424964d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o5 f424965e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s5 f424966f;

    public i5(Surface surface, o5 o5Var, s5 s5Var) {
        this.f424964d = surface;
        this.f424965e = o5Var;
        this.f424966f = s5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Surface surface = this.f424964d;
        Objects.toString(surface);
        o5 o5Var = this.f424965e;
        Objects.toString(o5Var);
        long j16 = o5Var.f425102e;
        s5 s5Var = this.f424966f;
        if (j16 != 0) {
            if (kotlin.jvm.internal.o.b(o5Var.f425104g, surface)) {
                return;
            } else {
                s5Var.f425170c.releaseSwapChain(o5Var.f425102e);
            }
        }
        o5Var.f425102e = s5Var.f425170c.createSwapChain(surface);
        if (o5Var.f425102e != 0) {
            o5Var.f425104g = surface;
            Objects.toString(o5Var);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderThumbPlayerPostProcessor", "Create swap chain failed. " + o5Var, null);
        }
    }
}
