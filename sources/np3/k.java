package np3;

import android.app.ProgressDialog;
import com.tencent.mm.autogen.events.ResetBadgeCountEvent;
import nt0.n9;

/* loaded from: classes7.dex */
public class k implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f313292d;

    public k(l lVar) {
        this.f313292d = lVar;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f313292d.f313293d.f313296c;
    }

    @Override // nt0.n9
    public void c() {
        l lVar = this.f313292d;
        ProgressDialog progressDialog = lVar.f313293d.f313295b;
        if (progressDialog != null) {
            progressDialog.dismiss();
            lVar.f313293d.f313295b = null;
        }
        new ResetBadgeCountEvent().e();
    }
}
