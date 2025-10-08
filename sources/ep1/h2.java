package ep1;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanMaterialCodeEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.vs;
import wq4.ii5;

/* loaded from: classes9.dex */
public class h2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ ScanMaterialCodeEvent f222769d;

    /* renamed from: e */
    public final /* synthetic */ Context f222770e;

    /* renamed from: f */
    public final /* synthetic */ j2 f222771f;

    public h2(j2 j2Var, ScanMaterialCodeEvent scanMaterialCodeEvent, Context context) {
        this.f222771f = j2Var;
        this.f222769d = scanMaterialCodeEvent;
        this.f222770e = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        j2 j2Var = this.f222771f;
        Dialog dialog = j2Var.f222779d;
        if (dialog != null && dialog.isShowing()) {
            j2Var.f222779d.dismiss();
            j2Var.f222779d = null;
        }
        rg0.j1.d().s(1800, this);
        q1 q1Var = (q1) n1Var;
        boolean z16 = q1Var.f200674i;
        ScanMaterialCodeEvent scanMaterialCodeEvent = this.f222769d;
        if (!z16 && !q1Var.f200675m) {
            vs vsVar = scanMaterialCodeEvent.f52078h;
            ii5 ii5Var = q1Var.f222828r;
            vsVar.f214400b = ii5Var.f401626f;
            vsVar.f214401c = ii5Var.f401627g;
        }
        if (q1Var.f200675m) {
            vs vsVar2 = scanMaterialCodeEvent.f52078h;
            String str2 = q1Var.f222828r.f401625e;
            vsVar2.f214399a = str2;
            if (x8.K0(str2)) {
                this.f222769d.f52078h.f214399a = this.f222770e.getString(R.string.l0g);
            }
        }
        if (q1Var.f200674i) {
            String str3 = q1Var.f200672g;
            scanMaterialCodeEvent.f52078h.f214399a = str3;
            if (x8.K0(str3)) {
                this.f222769d.f52078h.f214399a = this.f222770e.getString(R.string.l0g);
            }
        }
        ((go3.t0) scanMaterialCodeEvent.f52077g.f214292e).run();
    }
}
