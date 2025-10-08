package i05;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.model.e3;
import com.tencent.mm.ui.contact.privacy.SnsTagDetailUI;
import rg0.j1;

/* loaded from: classes7.dex */
public class s0 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ e3 f266055d;

    /* renamed from: e */
    public final /* synthetic */ SnsTagDetailUI f266056e;

    public s0(SnsTagDetailUI snsTagDetailUI, e3 e3Var) {
        this.f266056e = snsTagDetailUI;
        this.f266055d = e3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        j1.i();
        j1.n().f345592b.d(this.f266055d);
        int i16 = SnsTagDetailUI.L;
        SnsTagDetailUI snsTagDetailUI = this.f266056e;
        snsTagDetailUI.e7();
        snsTagDetailUI.T6();
    }
}
