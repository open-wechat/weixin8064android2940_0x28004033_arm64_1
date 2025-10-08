package rq0;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes6.dex */
public final class l9 extends ao0.p {

    /* renamed from: w, reason: collision with root package name */
    public volatile zj0.s0 f348124w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        zj0.s0 s0Var = this.f348124w;
        if (s0Var != null) {
            os0.s2 s2Var = (os0.s2) s0Var;
            synchronized (s2Var) {
                if (!s2Var.f322031b) {
                    s2Var.f322030a.a();
                }
            }
        }
        zj0.s0 s0Var2 = this.f348124w;
        if (s0Var2 != null) {
            os0.s2 s2Var2 = (os0.s2) s0Var2;
            synchronized (s2Var2) {
                if (!s2Var2.f322031b) {
                    s2Var2.f322031b = true;
                    s2Var2.f322030a.e();
                }
            }
        }
        super.onCleared();
    }
}
