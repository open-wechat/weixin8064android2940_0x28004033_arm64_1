package pj1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.box.webview.BoxWebView;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes6.dex */
public class b implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ c f327783d;

    public b(c cVar) {
        this.f327783d = cVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        m2.j("MicroMsg.Box.BoxHomeUI", "dismiss dialog", null);
        c cVar = this.f327783d;
        qj1.b bVar = cVar.f327788m;
        if (bVar != null) {
            if (bVar.f337596e != null) {
                j1.d().d(bVar.f337596e);
            }
            j1.d().s(1869, bVar);
        }
        BoxWebView boxWebView = cVar.f327787i;
        if (boxWebView != null) {
            boxWebView.removeJavascriptInterface("boxJSApi");
            cVar.f327787i.destroy();
            cVar.f327787i = null;
        }
    }
}
