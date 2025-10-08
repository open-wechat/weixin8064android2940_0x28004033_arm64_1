package hp1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.collect.ui.CollectCreateQRCodeNewUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ep1.t1 f263869d;

    /* renamed from: e */
    public final /* synthetic */ CollectCreateQRCodeNewUI f263870e;

    public b0(CollectCreateQRCodeNewUI collectCreateQRCodeNewUI, ep1.t1 t1Var) {
        this.f263870e = collectCreateQRCodeNewUI;
        this.f263869d = t1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ep1.t1 t1Var = this.f263869d;
        if (x8.K0(t1Var.f222850p)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectCreateQRCodeNewUI", "goto h5: %s", t1Var.f222850p);
        com.tencent.mm.wallet_core.ui.r1.Y(this.f263870e.getContext(), t1Var.f222850p, true);
    }
}
