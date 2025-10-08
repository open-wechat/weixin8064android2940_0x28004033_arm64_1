package qv2;

import android.webkit.ValueCallback;
import fk.j1;
import fk.k1;

/* loaded from: classes8.dex */
public class o implements j1 {

    /* renamed from: a */
    public final /* synthetic */ ValueCallback f340489a;

    public o(p pVar, ValueCallback valueCallback) {
        this.f340489a = valueCallback;
    }

    @Override // fk.j1
    public void a(String str, k1 k1Var) {
        ValueCallback valueCallback = this.f340489a;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }
}
