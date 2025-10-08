package c81;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f20808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f20809e;

    public w1(h2 h2Var, Bundle bundle) {
        this.f20809e = h2Var;
        this.f20808d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.webview.permission.v vVar;
        Bundle bundle = this.f20808d;
        boolean zContainsKey = bundle.containsKey("jsapi_preverify_fun_list");
        h2 h2Var = this.f20809e;
        if (!zContainsKey || (vVar = h2Var.f20710f) == null) {
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(h2Var.f20710f != null);
            m2.e("MicroMsg.MMDefaultWebViewStubCallback", "has JSAPI_CONTROL_BYTES wvPerm %b", objArr);
        } else {
            vVar.i(bundle);
        }
        gj4.m mVar = h2Var.f20709e;
        if (mVar != null) {
            mVar.p();
        }
    }
}
