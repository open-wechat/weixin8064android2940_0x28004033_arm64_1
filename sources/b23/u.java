package b23;

import android.app.Dialog;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class u implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f11320d;

    public u(v vVar) {
        this.f11320d = vVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        v vVar = this.f11320d;
        Dialog dialog = vVar.f11321d.f137076t;
        if (dialog != null && dialog.isShowing()) {
            vVar.f11321d.f137076t.hide();
        }
        if (vVar.f11321d.getContentView().getVisibility() == 8 || vVar.f11321d.getContentView().getVisibility() == 4) {
            m2.j("MicroMsg.LuckyMoneyPrepareUI", "usr cancel, & visibility not visiable, so finish", null);
            vVar.f11321d.finish();
        }
        vVar.f11321d.forceCancel();
    }
}
