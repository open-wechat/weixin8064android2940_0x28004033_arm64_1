package kk4;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.game.GameBaseWebViewUI;

/* loaded from: classes6.dex */
public class a extends v {

    /* renamed from: g */
    public final /* synthetic */ GameBaseWebViewUI f291019g;

    public a(GameBaseWebViewUI gameBaseWebViewUI) {
        this.f291019g = gameBaseWebViewUI;
    }

    @Override // kk4.v
    public void b(Bundle bundle) {
        try {
            v0 v0Var = this.f291019g.B1;
            if (v0Var == null || bundle == null) {
                return;
            }
            v0Var.f1(96, bundle);
        } catch (RemoteException unused) {
        }
    }
}
