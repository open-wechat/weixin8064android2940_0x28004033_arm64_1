package om4;

import android.util.Pair;
import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.PreferenceTitleCategory;
import com.tencent.mm.ui.base.preference.h0;
import java.util.Iterator;
import wq4.d56;
import wq4.e56;
import wq4.i56;

/* loaded from: classes4.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f321048d;

    public d(e eVar) {
        this.f321048d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxGamePushSettingUI wxGamePushSettingUI = this.f321048d.f321049d;
        e56 e56Var = wxGamePushSettingUI.f178342f;
        wxGamePushSettingUI.getClass();
        Iterator it = e56Var.f397957d.iterator();
        while (it.hasNext()) {
            d56 d56Var = (d56) it.next();
            if (!x8.K0(d56Var.f397139e) && d56Var.f397140f.size() > 0) {
                PreferenceTitleCategory preferenceTitleCategory = new PreferenceTitleCategory(wxGamePushSettingUI.getContext(), null);
                preferenceTitleCategory.S(d56Var.f397139e);
                ((h0) wxGamePushSettingUI.f178341e).d(preferenceTitleCategory, -1);
                Pair pair = new Pair(Integer.valueOf(d56Var.f397138d), d56Var.f397139e);
                Iterator it5 = d56Var.f397140f.iterator();
                while (it5.hasNext()) {
                    i56 i56Var = (i56) it5.next();
                    if (!x8.K0(i56Var.f401345d) && !x8.K0(i56Var.f401347f)) {
                        CheckBoxPreference checkBoxPreference = new CheckBoxPreference(wxGamePushSettingUI.getContext());
                        checkBoxPreference.J(i56Var.f401345d);
                        checkBoxPreference.f186195v = false;
                        checkBoxPreference.K = i56Var.f401346e;
                        checkBoxPreference.S(i56Var.f401347f);
                        ((h0) wxGamePushSettingUI.f178341e).d(checkBoxPreference, -1);
                        wxGamePushSettingUI.f178343g.add(i56Var);
                        wxGamePushSettingUI.f178344h.put(i56Var, pair);
                    }
                }
            }
        }
    }
}
