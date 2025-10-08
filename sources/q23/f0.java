package q23;

import android.webkit.ValueCallback;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class f0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332589a;

    public f0(b1 b1Var) {
        this.f332589a = b1Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) throws JSONException {
        oh5.l lVar = (oh5.l) obj;
        Object obj2 = lVar.f319907d;
        kotlin.jvm.internal.o.f(obj2, "<get-first>(...)");
        Object obj3 = lVar.f319908e;
        kotlin.jvm.internal.o.f(obj3, "<get-second>(...)");
        this.f332589a.J((String) obj2, (String) obj3, "JSBridge");
    }
}
