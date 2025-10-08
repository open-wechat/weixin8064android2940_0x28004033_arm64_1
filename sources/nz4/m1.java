package nz4;

import android.view.View;

/* loaded from: classes4.dex */
public final class m1 extends lp3.l0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f315716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Runnable runnable) {
        super(1, null);
        this.f315716e = runnable;
    }

    @Override // lp3.l0
    public void a(View view) {
        this.f315716e.run();
    }
}
