package t15;

import android.app.ProgressDialog;
import com.tencent.mm.ui.matrix.ManualDumpActivity;
import com.tencent.mm.vfs.r6;
import rd5.t0;

/* loaded from: classes4.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f360244d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ManualDumpActivity f360245e;

    public c(ManualDumpActivity manualDumpActivity, ProgressDialog progressDialog) {
        this.f360245e = manualDumpActivity;
        this.f360244d = progressDialog;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        r6 r6Var = new r6(this.f360245e.f195965p.getText().toString());
        String str = this.f360245e.getExternalCacheDir() + "/" + r6Var.getName() + ".zip";
        rj.x.a(r6Var, false, str);
        ((t0) t0.f344539d).B(new b(this, str));
    }
}
