package b45;

import com.tencent.mm.opensdk.modelmsg.WXStateSceneDataObject;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class m5 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXStateSceneDataObject f12206a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12207b;

    public m5(SendAppMessageWrapperUI sendAppMessageWrapperUI, WXStateSceneDataObject wXStateSceneDataObject) {
        this.f12207b = sendAppMessageWrapperUI;
        this.f12206a = wXStateSceneDataObject;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public void a(h21.b5 b5Var) throws JSONException {
        int i16 = SendAppMessageWrapperUI.C;
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12207b;
        sendAppMessageWrapperUI.R6();
        if (sendAppMessageWrapperUI.f197672y) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendAppMessageWrapperUI", "handleSendStatus cancelled", null);
            return;
        }
        WXStateSceneDataObject wXStateSceneDataObject = this.f12206a;
        if (b5Var == null) {
            sendAppMessageWrapperUI.T6(wXStateSceneDataObject, null, null, true, "");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "onGetWeAppInfo: nickName:%s userName:%s", b5Var.field_nickname, b5Var.field_username);
        String str = b5Var.field_smallHeadURL;
        String str2 = b5Var.field_bigHeadURL;
        boolean z16 = x8.f182599a;
        sendAppMessageWrapperUI.T6(wXStateSceneDataObject, null, str == null ? str2 : str, false, b5Var.field_nickname);
    }
}
