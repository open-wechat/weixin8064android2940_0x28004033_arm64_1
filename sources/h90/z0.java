package h90;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import nt0.w1;

@cv4.b
/* loaded from: classes7.dex */
public class z0 extends bv4.w implements i90.u0 {
    public void aa(boolean z16, long j16) {
        m2.j("MicroMsg.SafeSwitchTipDialog", "updateExtStatus2Values onPositionBtn. ConfigStorageLogic.getExtStatus2FromUserInfo() = " + w1.j(), null);
        long j17 = w1.j();
        long j18 = !z16 ? (~j16) & j17 : j17 | j16;
        rg0.j1.u().d().x(y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j18));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j18);
    }
}
