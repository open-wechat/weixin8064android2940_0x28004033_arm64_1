package y62;

import android.content.DialogInterface;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class bv implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ iv f430333d;

    public bv(iv ivVar) {
        this.f430333d = ivVar;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
        iv ivVar = this.f430333d;
        com.tencent.mm.sdk.platformtools.m2.j(ivVar.f430932m, "showAlertDialog dismiss", null);
        k kVar = (k) ivVar.controller(k.class);
        if (kVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(kVar.f431055m, "notifyWarningDismiss ".concat("showAlertDialog dismiss"), null);
            kVar.O3("liveWarningEnd", "");
        }
    }
}
