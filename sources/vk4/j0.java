package vk4;

import android.os.Looper;
import android.webkit.ValueCallback;

/* loaded from: classes6.dex */
public final class j0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f384015a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f384016b;

    public j0(k0 k0Var, di5.a aVar) {
        this.f384015a = k0Var;
        this.f384016b = aVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Looper.myQueue().addIdleHandler(new i0((String) obj, this.f384015a, this.f384016b));
    }
}
