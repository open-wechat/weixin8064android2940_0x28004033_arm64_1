package u81;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public final class t implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ w f371409d;

    public t(w wVar) {
        this.f371409d = wVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        w wVar = this.f371409d;
        di5.p pVar = wVar.f371430v;
        if (pVar != null) {
        }
        AppBrandRuntime appBrandRuntimeA = wVar.f371415d.a();
        if (appBrandRuntimeA != null) {
            appBrandRuntimeA.Y0(wVar.f371433y);
        }
    }
}
