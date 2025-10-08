package om4;

import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f321054d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Preference f321055e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f321056f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r f321057g;

    public h(WxGamePushSettingUI wxGamePushSettingUI, boolean z16, Preference preference, boolean z17, r rVar) {
        this.f321054d = z16;
        this.f321055e = preference;
        this.f321056f = z17;
        this.f321057g = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f321054d;
        r rVar = this.f321057g;
        boolean z17 = this.f321056f;
        Preference preference = this.f321055e;
        if (z16) {
            ((CheckBoxPreference) preference).W(z17);
            ((h0) rVar).notifyDataSetChanged();
        } else {
            ((CheckBoxPreference) preference).W(!z17);
            ((h0) rVar).notifyDataSetChanged();
        }
    }
}
