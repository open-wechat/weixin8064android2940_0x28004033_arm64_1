package b45;

import com.tencent.mm.opensdk.modelmsg.WXStateJumpChannelProfileInfo;
import com.tencent.mm.opensdk.modelmsg.WXStateSceneDataObject;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import org.json.JSONException;
import pp2.f8;

/* loaded from: classes7.dex */
public class o5 implements f8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WXStateJumpChannelProfileInfo f12234a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WXStateSceneDataObject f12235b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SendAppMessageWrapperUI f12236c;

    public o5(SendAppMessageWrapperUI sendAppMessageWrapperUI, WXStateJumpChannelProfileInfo wXStateJumpChannelProfileInfo, WXStateSceneDataObject wXStateSceneDataObject) {
        this.f12236c = sendAppMessageWrapperUI;
        this.f12234a = wXStateJumpChannelProfileInfo;
        this.f12235b = wXStateSceneDataObject;
    }

    public void a(int i16, int i17, Object obj) throws JSONException {
        int i18 = SendAppMessageWrapperUI.C;
        SendAppMessageWrapperUI sendAppMessageWrapperUI = this.f12236c;
        sendAppMessageWrapperUI.R6();
        if (sendAppMessageWrapperUI.f197672y) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SendAppMessageWrapperUI", "handleSendStatus cancelled", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "handleSendStatus getFinderContact errType: %s, errCode: %s, ret: %s", Integer.valueOf(i16), Integer.valueOf(i17), obj);
        if (i16 != 0 || i17 != 0 || !(obj instanceof FinderContact)) {
            this.f12236c.T6(this.f12235b, null, null, true, "");
            return;
        }
        FinderContact finderContact = (FinderContact) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SendAppMessageWrapperUI", "handleSendStatus getFinderContact success username: %s nickName:%s", finderContact.getUsername(), finderContact.getNickname());
        String username = finderContact.getUsername();
        WXStateJumpChannelProfileInfo wXStateJumpChannelProfileInfo = this.f12234a;
        wXStateJumpChannelProfileInfo.username = username;
        WXStateSceneDataObject wXStateSceneDataObject = this.f12235b;
        wXStateSceneDataObject.stateJumpInfo = wXStateJumpChannelProfileInfo;
        sendAppMessageWrapperUI.T6(wXStateSceneDataObject, null, finderContact.getHeadUrl(), false, finderContact.getNickname());
    }
}
