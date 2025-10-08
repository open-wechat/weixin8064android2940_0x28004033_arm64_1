package sz0;

import android.app.ProgressDialog;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f1 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f359730d;

    /* renamed from: e, reason: collision with root package name */
    public final e1 f359731e;

    /* renamed from: f, reason: collision with root package name */
    public ProgressDialog f359732f;

    public f1(Context context, e1 e1Var) {
        this.f359730d = context;
        this.f359731e = e1Var;
    }

    public final void a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        rz0.m1 m1Var = new rz0.m1(arrayList);
        rg0.j1.d().g(m1Var);
        Context context = this.f359730d;
        this.f359732f = tw4.e1.P(context, context.getString(R.string.g2a), this.f359730d.getString(R.string.g29), true, true, new c1(this, m1Var));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(i17);
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        objArr[2] = str;
        m2.j("MicroMsg.SendInviteGoogleContact", "[onSceneEnd] errType:%d,errCode:%d,errMsg:%s", objArr);
        if (n1Var.getType() != 489) {
            return;
        }
        ProgressDialog progressDialog = this.f359732f;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f359732f = null;
        }
        rg0.j1.d().s(489, this);
        if (i16 != 0 || i17 != 0) {
            m2.j("MicroMsg.SendInviteGoogleContact", "dealSendInviteFail", null);
            this.f359731e.getClass();
        } else {
            m2.j("MicroMsg.SendInviteGoogleContact", "dealSendInviteSuccess", null);
            tw4.e1.m(this.f359730d, R.string.g28, R.string.f46545yv, new d1(this));
        }
    }
}
