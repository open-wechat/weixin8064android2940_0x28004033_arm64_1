package da3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.n5;

/* loaded from: classes8.dex */
public final class n0 implements n5 {
    public void b(int i16) {
        if (rg0.j1.a()) {
            if (u3.j.a(a3.f181960a, "android.permission.READ_PHONE_STATE") != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GlobalMusicFloatBallManager", "initPhoneStatusWatcher not have read_phone_state perm", null);
                return;
            }
            if (i16 == 1 || i16 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GlobalMusicFloatBallManager", "onPhoneCall, removeCurrentBall, state:%s", Integer.valueOf(i16));
                ((rd5.t0) rd5.t0.f344539d).B(m0.f209481d);
            }
        }
    }
}
