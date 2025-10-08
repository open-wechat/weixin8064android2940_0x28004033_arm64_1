package y62;

import android.os.Bundle;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class og implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sg f431418d;

    public og(sg sgVar) {
        this.f431418d = sgVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        zd2.q0 q0Var = (zd2.q0) obj;
        int i16 = q0Var.f444007c.getInt("PARAM_FINDER_LIVE_GAME_TEAM_UP_GIFT_MODE", 0);
        Bundle bundle = q0Var.f444007c;
        boolean z16 = bundle.getBoolean("PARAM_FINDER_LIVE_IS_GAME_TEAM_UP_GIFT", false);
        String string = bundle.getString("PARAM_FINDER_LIVE_GIFT_ID", "");
        String str = string != null ? string : "";
        sg sgVar = this.f431418d;
        String str2 = sgVar.f431695m;
        StringBuilder sb6 = new StringBuilder("[onGiftSendInstantClick] result = ");
        xb5.m mVar = q0Var.f444005a;
        sb6.append(mVar);
        sb6.append(", mode = ");
        sb6.append(i16);
        sb6.append(", isFromGameTeamUp = ");
        sb6.append(z16);
        sb6.append(", giftId = ");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        if (mVar != xb5.m.f422282d && i16 == 9 && z16) {
            sgVar.W3(false, str);
        }
    }
}
