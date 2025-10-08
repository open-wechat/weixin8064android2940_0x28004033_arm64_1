package sg3;

import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes13.dex */
public class k implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356030d;

    public k(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356030d = facingCreateChatRoomAllInOneUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        Location location;
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356030d;
        if (facingCreateChatRoomAllInOneUI.f145556w || (location = facingCreateChatRoomAllInOneUI.f145545m) == null) {
            m2.s("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "cancel refresh chat room member.", null);
            return false;
        }
        facingCreateChatRoomAllInOneUI.R = new rg3.a(0, facingCreateChatRoomAllInOneUI.f145546n, facingCreateChatRoomAllInOneUI.f145557x, location.f179068d, location.f179069e, location.f179070f, location.f179071g, location.f179072h, location.f179073i);
        n8.e().g(facingCreateChatRoomAllInOneUI.R);
        return false;
    }
}
