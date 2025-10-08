package np3;

import android.app.ProgressDialog;
import com.tencent.mm.autogen.events.ResetBadgeCountEvent;
import nt0.o7;

/* loaded from: classes7.dex */
public class j implements o7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f313291a;

    public j(l lVar) {
        this.f313291a = lVar;
    }

    @Override // nt0.o7
    public void b(int i16, int i17) {
    }

    @Override // nt0.o7
    public void c(boolean z16) {
        l lVar = this.f313291a;
        ProgressDialog progressDialog = lVar.f313293d.f313295b;
        if (progressDialog != null) {
            progressDialog.dismiss();
            lVar.f313293d.f313295b = null;
        }
        new ResetBadgeCountEvent().e();
    }
}
