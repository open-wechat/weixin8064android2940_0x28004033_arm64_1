package b45;

import com.tencent.mm.opensdk.modelmsg.WXStateSceneDataObject;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class k5 implements j2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXStateSceneDataObject f12176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12177b;

    public k5(SendAppMessageWrapperUI sendAppMessageWrapperUI, WXStateSceneDataObject wXStateSceneDataObject) {
        this.f12177b = sendAppMessageWrapperUI;
        this.f12176a = wXStateSceneDataObject;
    }

    @Override // b45.j2
    public void a(String str, boolean z16) throws JSONException {
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12177b;
        if (z16) {
            WXStateSceneDataObject wXStateSceneDataObject = this.f12176a;
            int i16 = SendAppMessageWrapperUI.C;
            sendAppMessageWrapperUI.T6(wXStateSceneDataObject, str, null, false, "");
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SendAppMessageWrapperUI", "thumb img CDN upload fail!", null);
            com.tencent.mm.pluginsdk.model.app.d5.c(sendAppMessageWrapperUI, com.tencent.mm.pluginsdk.model.app.d5.a(sendAppMessageWrapperUI.getIntent().getExtras(), -1), true, false);
            sendAppMessageWrapperUI.finish();
        }
    }
}
