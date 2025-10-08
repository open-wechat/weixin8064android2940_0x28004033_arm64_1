package bg5;

import android.webkit.ValueCallback;
import com.tencent.xweb.l2;

/* loaded from: classes6.dex */
public class g0 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f15758a;

    public g0(i0 i0Var, ValueCallback valueCallback) {
        this.f15758a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        ValueCallback valueCallback = this.f15758a;
        if (obj == null) {
            valueCallback.onReceiveValue(null);
        } else {
            valueCallback.onReceiveValue(new l2(obj));
        }
    }
}
