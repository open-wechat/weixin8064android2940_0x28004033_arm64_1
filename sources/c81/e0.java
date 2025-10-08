package c81;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class e0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f20682a;

    public e0(v0 v0Var) {
        this.f20682a = v0Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j(this.f20682a.C1(), "evaluateJavascript " + ((String) obj), null);
    }
}
