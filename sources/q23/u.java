package q23;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public final class u implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332649a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f332650b;

    public u(b1 b1Var, int i16) {
        this.f332649a = b1Var;
        this.f332650b = i16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        o23.a aVar = this.f332649a.f332559g;
        kotlin.jvm.internal.o.d(str);
        aVar.a(this.f332650b, str);
    }
}
