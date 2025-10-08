package om4;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.e56;
import wq4.eh3;

/* loaded from: classes4.dex */
public class e implements h3 {

    /* renamed from: d */
    public final /* synthetic */ WxGamePushSettingUI f321049d;

    public e(WxGamePushSettingUI wxGamePushSettingUI) {
        this.f321049d = wxGamePushSettingUI;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            eh3 eh3Var = (eh3) oVar.f66621b.f66604a;
            if (eh3Var == null) {
                m2.e("MicroMsg.WxGamePushSettingUI", "GetUserSwitchResponse failed, response is null!", null);
            } else {
                WxGamePushSettingUI wxGamePushSettingUI = this.f321049d;
                wxGamePushSettingUI.f178345i.setVisibility(4);
                e56 e56Var = eh3Var.f398202d;
                if (e56Var != null && e56Var.f397957d.size() > 0) {
                    wxGamePushSettingUI.f178342f = eh3Var.f398202d;
                    wxGamePushSettingUI.runOnUiThread(new d(this));
                }
            }
        }
        return 0;
    }
}
