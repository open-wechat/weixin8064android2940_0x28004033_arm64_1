package qo4;

import android.app.ProgressDialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;
import wq4.oc6;

/* loaded from: classes9.dex */
public class h0 implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f338513a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f338514b;

    public h0(ProgressDialog progressDialog, Context context) {
        this.f338513a = progressDialog;
        this.f338514b = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qo4.i0
    public void b(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
        oc6 oc6VarL;
        Context context;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DeepLinkHelper", "DeepLinkHelper.DeepLinkCallback, %d, %d, %s, %b", Integer.valueOf(i16), Integer.valueOf(i17), str, Boolean.valueOf(z16));
        ProgressDialog progressDialog = this.f338513a;
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
        }
        if (n1Var == 0 || i16 == 0 || i17 == 0 || !(n1Var instanceof p90.h) || (oc6VarL = ((com.tencent.mm.modelsimple.i1) ((p90.h) n1Var)).L()) == null || (context = this.f338514b) == null || x8.K0(oc6VarL.f406474g)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(context.getString(R.string.f46545yv));
        sb6.append(" : ");
        String str2 = oc6VarL.f406474g;
        if (str2 == null) {
            str2 = "";
        }
        sb6.append(str2);
        u7.makeText(context, sb6.toString(), 0).show();
    }
}
