package fi2;

import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.jp1;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PlayTogetherVoiceRoomLinkMicView f229592d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView) {
        super(0);
        this.f229592d = playTogetherVoiceRoomLinkMicView;
    }

    @Override // di5.a
    public Object invoke() {
        FinderItem feedObject;
        FinderObject feedObject2;
        jp1 liveInfo;
        StringBuilder sb6 = new StringBuilder("NearbyLivePreviewView, live url=");
        ug2.g0 g0Var = this.f229592d.f115210i;
        sb6.append((g0Var == null || (feedObject = g0Var.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (liveInfo = feedObject2.getLiveInfo()) == null) ? null : liveInfo.getString(3));
        return sb6.toString();
    }
}
