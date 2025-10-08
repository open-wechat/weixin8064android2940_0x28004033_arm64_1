package b23;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;

/* loaded from: classes10.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f11303d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f11304e;

    public m(o oVar, View view) {
        this.f11304e = oVar;
        this.f11303d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f11304e;
        boolean zIsShown = oVar.f11309g.f137074r.isShown();
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = oVar.f11309g;
        View view = this.f11303d;
        if (!zIsShown && view.isShown()) {
            SnsLuckyMoneyPrepareUI.M6(snsLuckyMoneyPrepareUI);
        }
        snsLuckyMoneyPrepareUI.f137073q.setXMode(oVar.f11307e);
        snsLuckyMoneyPrepareUI.f137073q.setInputEditText((EditText) view);
        ((InputMethodManager) snsLuckyMoneyPrepareUI.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
