package q13;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes6.dex */
public class k implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f332269d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f332270e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ EditText f332271f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332272g;

    public k(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, boolean z16, int i16, EditText editText) {
        this.f332272g = wxaLuckyMoneyPrepareUI;
        this.f332269d = z16;
        this.f332270e = i16;
        this.f332271f = editText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        if (!view.isFocused() || this.f332269d) {
            new q3().postDelayed(new j(this), 200L);
        } else {
            ((InputMethodManager) this.f332272g.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            new q3().postDelayed(new i(this, view), 300L);
        }
    }
}
