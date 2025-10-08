package b23;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class o implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f11306d;

    /* renamed from: e */
    public final /* synthetic */ int f11307e;

    /* renamed from: f */
    public final /* synthetic */ EditText f11308f;

    /* renamed from: g */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11309g;

    public o(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, boolean z16, int i16, EditText editText) {
        this.f11309g = snsLuckyMoneyPrepareUI;
        this.f11306d = z16;
        this.f11307e = i16;
        this.f11308f = editText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (!view.isFocused() || this.f11306d) {
            new q3().postDelayed(new n(this), 200L);
        } else {
            ((InputMethodManager) this.f11309g.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new q3().postDelayed(new m(this, view), 300L);
        }
    }
}
