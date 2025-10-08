package gh3;

import android.app.ProgressDialog;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f247166d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f247167e;

    public g(h hVar, ProgressDialog progressDialog, q3 q3Var) {
        this.f247166d = progressDialog;
        this.f247167e = q3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ProgressDialog progressDialog = this.f247166d;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f247167e.sendEmptyMessage(0);
        }
    }
}
