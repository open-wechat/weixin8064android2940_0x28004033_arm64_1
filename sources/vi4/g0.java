package vi4;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class g0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f382843a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f382844b;

    public g0(m0 m0Var, di5.a aVar) {
        this.f382843a = m0Var;
        this.f382844b = aVar;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j(this.f382843a.f382862e, "execute js success!", null);
        di5.a aVar = this.f382844b;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
