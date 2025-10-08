package c81;

import android.os.Bundle;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.ui.tools.widget.s3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class m0 extends d3 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v0 f20738b;

    public m0(v0 v0Var) {
        this.f20738b = v0Var;
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void e() {
        v0 v0Var = this.f20738b;
        try {
            com.tencent.mm.plugin.webview.stub.v0 v0VarE0 = v0Var.e0();
            u0 u0Var = v0Var.f20803b2;
            v0VarE0.Re(new s3(new WeakReference(u0Var)), v0Var.V());
            com.tencent.mm.plugin.webview.stub.v0 v0VarE02 = v0Var.e0();
            boolean z16 = true;
            Bundle bundle = new Bundle(1);
            Bundle bundle2 = new Bundle(1);
            bundle2.putString("key_webview_container_env", "miniProgram");
            bundle.putBundle("jsapiargs", bundle2);
            v0VarE02.Qe(20, bundle, v0Var.V());
            v0Var.g0().f247436n = new s3(new WeakReference(u0Var));
            String str = v0Var.Z1;
            if (str != null && !wk5.n0.K(str)) {
                z16 = false;
            }
            if (!z16) {
                String str2 = v0Var.Z1;
                kotlin.jvm.internal.o.d(str2);
                v0Var.s0(str2);
            }
        } catch (Exception e16) {
            m2.e(v0Var.C1(), "onBinded exception:" + e16, null);
        }
        m mVar = v0Var.T1;
        if (mVar != null) {
            mVar.f20652f = v0Var.e0();
        } else {
            kotlin.jvm.internal.o.o("viewScanHelper");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.webview.core.d3
    public void k(int i16, String reqUrl, sz2 response) {
        kotlin.jvm.internal.o.g(reqUrl, "reqUrl");
        kotlin.jvm.internal.o.g(response, "response");
        String str = response.f410298d;
        v0 v0Var = this.f20738b;
        v0Var.Y1 = str;
        m mVar = v0Var.T1;
        if (mVar != null) {
            mVar.f20653g = v0Var.Q;
        } else {
            kotlin.jvm.internal.o.o("viewScanHelper");
            throw null;
        }
    }
}
