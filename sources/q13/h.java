package q13;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.appbrand.ui.prepare.WxaLuckyMoneyPrepareUI;

/* loaded from: classes6.dex */
public class h implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f332263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditText f332264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxaLuckyMoneyPrepareUI f332265f;

    public h(WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI, EditText editText, EditText editText2) {
        this.f332265f = wxaLuckyMoneyPrepareUI;
        this.f332263d = editText;
        this.f332264e = editText2;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        this.f332263d.setOnClickListener(null);
        this.f332264e.setOnClickListener(null);
        WxaLuckyMoneyPrepareUI wxaLuckyMoneyPrepareUI = this.f332265f;
        wxaLuckyMoneyPrepareUI.setEditFocusListener(wxaLuckyMoneyPrepareUI.f136366o, 2, false);
        wxaLuckyMoneyPrepareUI.setEditFocusListener(wxaLuckyMoneyPrepareUI.f136365n, 0, false);
    }
}
