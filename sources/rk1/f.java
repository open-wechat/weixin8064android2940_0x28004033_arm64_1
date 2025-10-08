package rk1;

import android.webkit.ValueCallback;
import di5.p;

/* loaded from: classes6.dex */
public final class f implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f346729a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f346730b;

    public f(p pVar, String str) {
        this.f346729a = pVar;
        this.f346730b = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        this.f346729a.invoke(Boolean.TRUE, this.f346730b);
    }
}
