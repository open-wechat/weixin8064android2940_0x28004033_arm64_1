package t42;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.g0 f361097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f361098e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e6 f361099f;

    public m6(androidx.lifecycle.g0 g0Var, MMActivity mMActivity, e6 e6Var) {
        this.f361097d = g0Var;
        this.f361098e = mMActivity;
        this.f361099f = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ah0.v.x(this.f361097d, this.f361098e, this.f361099f);
    }
}
