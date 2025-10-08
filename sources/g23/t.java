package g23;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import com.tencent.mm.wallet_core.ui.MMScrollView;

/* loaded from: classes.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f235216e;

    public t(c0 c0Var, kotlin.jvm.internal.f0 f0Var) {
        this.f235215d = c0Var;
        this.f235216e = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMScrollView mMScrollView;
        AppCompatActivity activity = this.f235215d.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        if (luckyMoneyNewPrepareUI == null || (mMScrollView = luckyMoneyNewPrepareUI.f137601y) == null) {
            return;
        }
        mMScrollView.smoothScrollTo(0, this.f235216e.f292775d);
    }
}
