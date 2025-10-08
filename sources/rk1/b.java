package rk1;

import android.webkit.ValueCallback;
import di5.l;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f346724a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f346725b;

    public b(l lVar, Continuation continuation) {
        this.f346724a = lVar;
        this.f346725b = continuation;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        o.d(str);
        this.f346724a.invoke(str);
        this.f346725b.resumeWith(Result.m311constructorimpl(str));
    }
}
