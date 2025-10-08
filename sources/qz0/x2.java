package qz0;

import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMobileVerifyUI;

/* loaded from: classes7.dex */
public class x2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileVerifyUI f341166d;

    public x2(BindMobileVerifyUI bindMobileVerifyUI) {
        this.f341166d = bindMobileVerifyUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        BindMobileVerifyUI bindMobileVerifyUI = this.f341166d;
        Integer numValueOf = Integer.valueOf(bindMobileVerifyUI.f68824o.intValue() - 1);
        bindMobileVerifyUI.f68824o = numValueOf;
        if (numValueOf.intValue() > 0) {
            bindMobileVerifyUI.f68822m.setText(bindMobileVerifyUI.getResources().getQuantityString(R.plurals.f45657v, bindMobileVerifyUI.f68824o.intValue(), bindMobileVerifyUI.f68824o));
            return;
        }
        bindMobileVerifyUI.f68822m.setText(bindMobileVerifyUI.getResources().getQuantityString(R.plurals.f45657v, 0, 0));
        com.tencent.mm.sdk.platformtools.e4 e4Var = bindMobileVerifyUI.f68826q;
        if (e4Var != null && !e4Var.e()) {
            bindMobileVerifyUI.f68826q.d();
        }
        bindMobileVerifyUI.f68826q = null;
    }
}
