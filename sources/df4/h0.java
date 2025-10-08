package df4;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes6.dex */
public final class h0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f210983d;

    /* renamed from: e */
    public final /* synthetic */ i0 f210984e;

    public h0(Activity activity, i0 i0Var) {
        this.f210983d = activity;
        this.f210984e = i0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Activity activity = this.f210983d;
        boolean zIsFinishing = activity.isFinishing();
        i0 i0Var = this.f210984e;
        if (!zIsFinishing && !activity.isDestroyed()) {
            m2.j("MicroMsg.WeCoinMidasInitializer", "cancelPrepareRecharge, mPrepareCgi: " + i0Var.f210990d, null);
            bf4.h hVar = i0Var.f210990d;
            if (hVar != null) {
                hVar.e();
            }
            activity.finish();
        }
        r3 r3Var = i0Var.f210989c;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        r3Var.dismiss();
        i0Var.f210989c = null;
    }
}
