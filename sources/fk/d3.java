package fk;

import android.webkit.ValueCallback;

/* loaded from: classes8.dex */
public class d3 implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f229963a;

    public d3(l3 l3Var, ValueCallback valueCallback) {
        this.f229963a = valueCallback;
    }

    @Override // fk.j1
    public void a(String str, k1 k1Var) {
        this.f229963a.onReceiveValue(str);
    }
}
