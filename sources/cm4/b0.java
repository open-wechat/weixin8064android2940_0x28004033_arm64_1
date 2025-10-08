package cm4;

import com.tencent.mm.plugin.wepkg.model.p0;
import wq4.hw4;

/* loaded from: classes6.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hw4 f25312d;

    public b0(hw4 hw4Var) {
        this.f25312d = hw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0.b().e(this.f25312d, -1);
    }
}
