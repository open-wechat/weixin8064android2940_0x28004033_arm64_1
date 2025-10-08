package q23;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public final class u0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332651a;

    public u0(b1 b1Var) {
        this.f332651a = b1Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f332651a.onCreated();
    }
}
