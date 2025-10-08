package sz0;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final Context f359700d;

    /* renamed from: e */
    public final z0 f359701e;

    /* renamed from: f */
    public ProgressDialog f359702f;

    /* renamed from: g */
    public final boolean f359703g;

    public a1(Context context, z0 z0Var) {
        this.f359703g = true;
        this.f359700d = context;
        this.f359701e = z0Var;
        this.f359703g = true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() != 116) {
            return;
        }
        ProgressDialog progressDialog = this.f359702f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f359702f = null;
        }
        rg0.j1.d().s(116, this);
        z0 z0Var = this.f359701e;
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.SendInviteEmail", "dealSendInviteEmailFail", null);
            z0Var.getClass();
            return;
        }
        m2.j("MicroMsg.SendInviteEmail", "dealSendInviteEmailSuccess", null);
        if (!this.f359703g) {
            ((g0) z0Var).f359734a.f359740d.finish();
        } else {
            tw4.e1.m(this.f359700d, R.string.g28, R.string.yv, new y0(this));
        }
    }
}
