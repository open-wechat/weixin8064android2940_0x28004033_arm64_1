package sg3;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.mm.sdk.platformtools.l2;
import tw4.e1;

/* loaded from: classes13.dex */
public class r implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356037d;

    public r(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356037d = facingCreateChatRoomAllInOneUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) throws Resources.NotFoundException {
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356037d;
        if (z16) {
            Location location = new Location(f17, f16, (int) d17, i16, "", "");
            if (!(location.f179068d == -85.0f || location.f179069e == -1000.0f)) {
                facingCreateChatRoomAllInOneUI.f145545m = location;
                facingCreateChatRoomAllInOneUI.f145543h = true;
                FacingCreateChatRoomAllInOneUI.L6(facingCreateChatRoomAllInOneUI);
            }
        } else {
            if (!facingCreateChatRoomAllInOneUI.L && !l2.a()) {
                facingCreateChatRoomAllInOneUI.L = true;
                e1.B(facingCreateChatRoomAllInOneUI, facingCreateChatRoomAllInOneUI.getString(R.string.fs_), facingCreateChatRoomAllInOneUI.getString(R.string.f46545yv), facingCreateChatRoomAllInOneUI.getString(R.string.g6z), facingCreateChatRoomAllInOneUI.getString(R.string.f46319sg), false, new q(this), null);
            }
            facingCreateChatRoomAllInOneUI.f145543h = false;
        }
        return false;
    }
}
