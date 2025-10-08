package kk4;

import android.content.ComponentName;
import android.os.IBinder;
import com.tencent.mm.plugin.webview.stub.t0;
import com.tencent.mm.plugin.webview.stub.v0;
import com.tencent.mm.plugin.webview.ui.tools.widget.r3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class s extends r3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f291098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, r rVar) {
        super(tVar);
        this.f291098e = tVar;
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r3, android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m2.j("MicroMsg.GameFloatWebViewClient", "onServiceConnected", null);
        t tVar = this.f291098e;
        if (tVar.f177369b == null) {
            m2.e("MicroMsg.GameFloatWebViewClient", "onServiceConnected, activity destroyed", null);
            return;
        }
        try {
            tVar.f177371d = t0.c(iBinder);
            tVar.f177371d.Re(tVar.B, tVar.f177369b.hashCode());
            tVar.K();
            v0 v0Var = tVar.f177371d;
            com.tencent.mm.plugin.webview.permission.v vVar = tVar.f177372e;
            ((p) tVar).C.f291084f = v0Var;
            tVar.M();
        } catch (Exception e16) {
            m2.e("MicroMsg.GameFloatWebViewClient", "addCallback fail, ex = %s", e16.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.widget.r3, android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        super.onServiceDisconnected(componentName);
    }
}
