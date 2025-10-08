package ep1;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ScanMaterialCodeEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.vs;
import wq4.mi5;

/* loaded from: classes9.dex */
public class i2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ ScanMaterialCodeEvent f222775d;

    /* renamed from: e */
    public final /* synthetic */ Context f222776e;

    /* renamed from: f */
    public final /* synthetic */ j2 f222777f;

    public i2(j2 j2Var, ScanMaterialCodeEvent scanMaterialCodeEvent, Context context) {
        this.f222777f = j2Var;
        this.f222775d = scanMaterialCodeEvent;
        this.f222776e = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        j2 j2Var = this.f222777f;
        Dialog dialog = j2Var.f222779d;
        if (dialog != null && dialog.isShowing()) {
            j2Var.f222779d.dismiss();
            j2Var.f222779d = null;
        }
        rg0.j1.d().s(2811, this);
        fp1.e eVar = (fp1.e) n1Var;
        boolean z16 = eVar.f200674i;
        ScanMaterialCodeEvent scanMaterialCodeEvent = this.f222775d;
        if (!z16 && !eVar.f200675m) {
            vs vsVar = scanMaterialCodeEvent.f52078h;
            mi5 mi5Var = eVar.f232569r;
            vsVar.f214400b = mi5Var.f404922f;
            vsVar.f214401c = mi5Var.f404923g;
        }
        if (eVar.f200675m) {
            vs vsVar2 = scanMaterialCodeEvent.f52078h;
            String str2 = eVar.f232569r.f404921e;
            vsVar2.f214399a = str2;
            if (x8.K0(str2)) {
                this.f222775d.f52078h.f214399a = this.f222776e.getString(R.string.l0g);
            }
        }
        if (eVar.f200674i) {
            String str3 = eVar.f200672g;
            scanMaterialCodeEvent.f52078h.f214399a = str3;
            if (x8.K0(str3)) {
                this.f222775d.f52078h.f214399a = this.f222776e.getString(R.string.l0g);
            }
        }
        ((go3.t0) scanMaterialCodeEvent.f52077g.f214292e).run();
    }
}
