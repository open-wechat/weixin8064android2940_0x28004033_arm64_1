package kk4;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.plugin.webview.stub.v0;

/* loaded from: classes6.dex */
public class g extends v {

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f291049g;

    public g(q qVar) {
        this.f291049g = qVar;
    }

    @Override // kk4.v
    public void b(Bundle bundle) {
        try {
            v0 v0Var = this.f291049g.f291084f;
            if (v0Var == null || bundle == null) {
                return;
            }
            v0Var.f1(96, bundle);
        } catch (RemoteException unused) {
        }
    }
}
