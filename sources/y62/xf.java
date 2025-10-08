package y62;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class xf implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ ag f432166d;

    public xf(ag agVar) {
        this.f432166d = agVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        n82.c securityDataScope;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarP3 = this.f432166d.P3();
        if (k0VarP3 == null || (securityDataScope = k0VarP3.getSecurityDataScope()) == null) {
            return;
        }
        kotlinx.coroutines.y0.c(securityDataScope, null);
    }
}
