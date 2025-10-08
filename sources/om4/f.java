package om4;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.wxgamecard.ui.WxGamePushSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.mq5;

/* loaded from: classes4.dex */
public class f implements h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f321050d;

    public f(WxGamePushSettingUI wxGamePushSettingUI, i iVar) {
        this.f321050d = iVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        boolean z16;
        if (i16 == 0 && i17 == 0) {
            if (((mq5) oVar.f66621b.f66604a) == null) {
                m2.e("MicroMsg.WxGamePushSettingUI", "SetUserSwitchResponse failed, response is null!", null);
                z16 = false;
            } else {
                z16 = true;
            }
            i iVar = this.f321050d;
            if (iVar != null) {
                iVar.a(z16);
            }
        }
        return 0;
    }
}
