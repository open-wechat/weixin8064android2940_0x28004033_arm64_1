package qz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMobilePolicyUI;

/* loaded from: classes7.dex */
public class f2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BindMobilePolicyUI f341003a;

    public f2(BindMobilePolicyUI bindMobilePolicyUI) {
        this.f341003a = bindMobilePolicyUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        BindMobilePolicyUI bindMobilePolicyUI = this.f341003a;
        if (z16) {
            int i16 = BindMobilePolicyUI.D;
            bindMobilePolicyUI.Y6(12905);
            return;
        }
        int i17 = BindMobilePolicyUI.D;
        bindMobilePolicyUI.Y6(12904);
        final oz0.c cVar = new oz0.c(3, (String) rg0.j1.u().d().l(274436, null), bindMobilePolicyUI.B);
        rg0.j1.d().g(cVar);
        if (!bindMobilePolicyUI.f68781z) {
            bindMobilePolicyUI.M6();
            return;
        }
        rg0.j1.d().a(268, bindMobilePolicyUI);
        bindMobilePolicyUI.C = com.tencent.mm.ui.widget.dialog.r3.d(bindMobilePolicyUI, bindMobilePolicyUI.getString(R.string.f46364tq), true, 0, new DialogInterface.OnCancelListener() { // from class: qz0.f2$$a
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                f2 f2Var = this.f341004d;
                f2Var.getClass();
                rg0.j1.d().d(cVar);
                rg0.j1.d().s(268, f2Var.f341003a);
            }
        });
        bindMobilePolicyUI.C.show();
    }
}
