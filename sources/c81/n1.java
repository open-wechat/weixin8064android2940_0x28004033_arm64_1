package c81;

import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes6.dex */
public final class n1 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f20742a;

    public n1(r1 r1Var) {
        this.f20742a = r1Var;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        k6 k6VarT1;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var;
        String str = (String) obj;
        if ((str == null || str.length() == 0) || (k6VarT1 = this.f20742a.getPageView().T1()) == null || (c0Var = (com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p) == null) {
            return;
        }
        c0Var.e("onDumpWebviewDom", str, 0);
    }
}
