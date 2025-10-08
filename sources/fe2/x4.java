package fe2;

import com.tencent.mm.plugin.finder.live.plugin.y60;

/* loaded from: classes3.dex */
public final class x4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228383d;

    public x4(l5 l5Var) {
        this.f228383d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y60 y60Var = this.f228383d.L;
        if (y60Var != null) {
            y60.z1(y60Var, Boolean.TRUE, null, 2, null);
        }
    }
}
