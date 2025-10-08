package um;

import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f374221d;

    public u(a0 a0Var) {
        this.f374221d = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BaseMvvmActivity baseMvvmActivityC3 = this.f374221d.C3();
        if (baseMvvmActivityC3 != null) {
            baseMvvmActivityC3.showVKB();
        }
    }
}
