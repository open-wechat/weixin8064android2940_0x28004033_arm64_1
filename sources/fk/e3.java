package fk;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class e3 implements j1 {

    /* renamed from: a */
    public final /* synthetic */ ValueCallback f229972a;

    public e3(f3 f3Var, ValueCallback valueCallback) {
        this.f229972a = valueCallback;
    }

    @Override // fk.j1
    public void a(String str, k1 k1Var) {
        ValueCallback valueCallback = this.f229972a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }
}
