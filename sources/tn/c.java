package tn;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f365934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f365935e;

    public c(Context context, di5.l lVar) {
        this.f365934d = context;
        this.f365935e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f365934d;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        n nVar = n.f365950a;
        di5.l lVar = this.f365935e;
        if (lVar == null) {
            lVar = n.f365954e;
        }
        Dialog dialog = lVar != null ? (Dialog) lVar.invoke(context) : null;
        n.f365955f = dialog;
        if (dialog != null) {
            dialog.show();
        }
        m2.s("MicroMsg.CameraCompat", "show: mErrAlertHold=" + n.f365955f, null);
        zn.a.a(1, "openCameraErrAlert", new Throwable(), null, new String[0]);
    }
}
