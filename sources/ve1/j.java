package ve1;

import android.webkit.ValueCallback;
import fk.j1;
import fk.k1;

/* loaded from: classes8.dex */
public class j implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f381261a;

    public j(c cVar, ValueCallback valueCallback) {
        this.f381261a = valueCallback;
    }

    @Override // fk.j1
    public void a(String str, k1 k1Var) {
        this.f381261a.onReceiveValue(str);
    }
}
