package ef4;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public final class n implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f221036d;

    public n(s sVar) {
        this.f221036d = sVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s sVar = this.f221036d;
        if (!sVar.f221078a.isFinishing() && !sVar.f221078a.isDestroyed()) {
            df4.h hVar = sVar.f221082e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RechargeProductsDialogViewModel", "cancelGetPriceListRequest, mGetPriceListCgi: " + hVar.f210977i, null);
            bf4.g gVar = hVar.f210977i;
            if (gVar != null) {
                gVar.e();
            }
            hVar.A3(8, 2, 0, "");
            sVar.f221078a.finish();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = sVar.f221088k;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        r3Var.dismiss();
        sVar.f221088k = null;
    }
}
