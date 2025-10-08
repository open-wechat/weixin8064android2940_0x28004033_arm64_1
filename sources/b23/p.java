package b23;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.plugin.luckymoney.sns.SnsLuckyMoneyPrepareUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean f11310d;

    /* renamed from: e */
    public final /* synthetic */ int f11311e;

    /* renamed from: f */
    public final /* synthetic */ EditText f11312f;

    /* renamed from: g */
    public final /* synthetic */ SnsLuckyMoneyPrepareUI f11313g;

    public p(SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI, boolean z16, int i16, EditText editText) {
        this.f11313g = snsLuckyMoneyPrepareUI;
        this.f11310d = z16;
        this.f11311e = i16;
        this.f11312f = editText;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsLuckyMoneyPrepareUI snsLuckyMoneyPrepareUI = this.f11313g;
        boolean zIsShown = snsLuckyMoneyPrepareUI.f137074r.isShown();
        boolean z16 = this.f11310d;
        if (!zIsShown && !z16) {
            SnsLuckyMoneyPrepareUI.M6(snsLuckyMoneyPrepareUI);
            snsLuckyMoneyPrepareUI.f137073q.setXMode(this.f11311e);
        } else if (z16) {
            snsLuckyMoneyPrepareUI.hideTenpayKB();
            ((InputMethodManager) snsLuckyMoneyPrepareUI.getContext().getSystemService("input_method")).showSoftInput(this.f11312f, 0);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/sns/SnsLuckyMoneyPrepareUI$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
