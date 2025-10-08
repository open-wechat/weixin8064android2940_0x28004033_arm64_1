package kh4;

import android.webkit.ValueCallback;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f289547a;

    public s(di5.l function) {
        kotlin.jvm.internal.o.g(function, "function");
        this.f289547a = function;
    }

    @Override // android.webkit.ValueCallback
    public final /* synthetic */ void onReceiveValue(Object obj) {
        this.f289547a.invoke(obj);
    }
}
