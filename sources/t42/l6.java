package t42;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.j0 f361071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f361072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e6 f361073f;

    public l6(androidx.lifecycle.j0 j0Var, MMActivity mMActivity, e6 e6Var) {
        this.f361071d = j0Var;
        this.f361072e = mMActivity;
        this.f361073f = e6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ah0.v.x(this.f361071d, this.f361072e, this.f361073f);
    }
}
