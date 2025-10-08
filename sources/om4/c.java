package om4;

import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes4.dex */
public class c implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Preference f321046a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxGamePushSettingUI f321047b;

    public c(WxGamePushSettingUI wxGamePushSettingUI, Preference preference) {
        this.f321047b = wxGamePushSettingUI;
        this.f321046a = preference;
    }

    @Override // om4.i
    public void a(boolean z16) {
        WxGamePushSettingUI wxGamePushSettingUI = this.f321047b;
        x3.h(new h(wxGamePushSettingUI, z16, this.f321046a, false, wxGamePushSettingUI.f178341e));
    }
}
