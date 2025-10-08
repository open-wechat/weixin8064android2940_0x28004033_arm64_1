package g23;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewPrepareUI;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class s implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f235214d;

    public s(c0 c0Var) {
        this.f235214d = c0Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = editable != null ? editable.toString() : null;
        c0 c0Var = this.f235214d;
        AppCompatActivity activity = c0Var.getActivity();
        LuckyMoneyNewPrepareUI luckyMoneyNewPrepareUI = activity instanceof LuckyMoneyNewPrepareUI ? (LuckyMoneyNewPrepareUI) activity : null;
        boolean z16 = luckyMoneyNewPrepareUI != null ? luckyMoneyNewPrepareUI.f137560c2 : false;
        boolean z17 = true;
        if (z16) {
            if (!(string == null || string.length() == 0) && c0Var.f235169h && c0Var.f235171m != null) {
                z17 = false;
            }
        }
        m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[afterTextChanged] interruptRecommend: " + z17 + "\uff0ctext\uff1a" + string + "\uff0cisNewStyle:" + z16 + "\uff0cneedRecommendCoverInfo\uff1a" + c0Var.f235169h + "\uff0crecommendCoverInfoInterval\uff1a" + c0Var.f235170i, null);
        if (z17) {
            m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[afterTextChanged] no need RecommendCoverInfo\uff0cdoHideRecommendStyle", null);
            m2.j("MicroMsg.LuckyMoneyNewPrepareUIRecommendUIC", "[resetRecommendData]", null);
            c0Var.f235166e.clear();
            c0Var.f235181w = "";
            c0Var.f235178t = "";
            c0Var.f235180v = "";
            c0Var.D3(false);
            return;
        }
        e4 e4Var = c0Var.f235172n;
        if (e4Var != null) {
            e4Var.d();
            c0Var.f235172n = null;
        }
        e4 e4Var2 = new e4(new r(string, z17, c0Var), false);
        c0Var.f235172n = e4Var2;
        long j16 = 150 + c0Var.f235170i;
        e4Var2.c(j16, j16);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
