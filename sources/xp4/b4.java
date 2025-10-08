package xp4;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class b4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f425910d;

    public b4(d4 d4Var) {
        this.f425910d = d4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d4 d4Var = this.f425910d;
        d4Var.f425938w = false;
        d4Var.f425939x = false;
        d4Var.d();
        d4Var.f425940y = new com.tencent.mm.pluginsdk.model.a3(1, d4Var.f425928m, d4Var.f425930o, d4Var.f425931p, d4Var.f425932q, "", d4Var.f425933r, d4Var.f425936u, "");
        if (!x8.K0(d4Var.f425934s)) {
            d4Var.f425940y.U(d4Var.f425934s, d4Var.f425935t);
        }
        d4Var.f425940y.T("");
        d4Var.f425940y.V(0);
        d4Var.f425940y.S(d4Var.f425938w);
        rg0.j1.n().f345592b.g(d4Var.f425940y);
    }
}
